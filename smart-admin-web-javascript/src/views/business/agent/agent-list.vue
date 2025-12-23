<!--
  * 智能体列表
  *
  * @Author:    1024创新实验室
  * @Date:      2024-12-19
  * @Wechat:    zhuda1024
  * @Email:     lab1024@163.com
  * @Copyright  1024创新实验室 （ https://1024lab.net ），Since 2012
-->
<template>
  <!---------- 查询表单form begin ----------->
  <a-form class="smart-query-form">
    <a-row class="smart-query-form-row" v-privilege="'agent:query'">
      <a-form-item label="智能体名称" class="smart-query-form-item">
        <a-input style="width: 200px" v-model:value="queryForm.searchWord" placeholder="请输入智能体名称" />
      </a-form-item>

      <a-form-item label="拥有者" class="smart-query-form-item">
        <a-input style="width: 200px" v-model:value="queryForm.ownerName" placeholder="请输入拥有者名称" />
      </a-form-item>

      <a-form-item label="状态" name="status" class="smart-query-form-item">
        <SmartEnumSelect enum-name="AGENT_STATUS_ENUM" v-model:value="queryForm.status" width="160px" />
      </a-form-item>

      <a-form-item class="smart-query-form-item">
        <a-button-group>
          <a-button type="primary" @click="onSearch" v-privilege="'agent:query'">
            <template #icon>
              <SearchOutlined />
            </template>
            查询
          </a-button>
          <a-button @click="resetQuery" v-privilege="'agent:query'">
            <template #icon>
              <ReloadOutlined />
            </template>
            重置
          </a-button>
        </a-button-group>
      </a-form-item>
    </a-row>
  </a-form>
  <!---------- 查询表单form end ----------->

  <a-card size="small" :bordered="false" :hoverable="true">
    <!---------- 表格操作行 begin ----------->
    <a-row class="smart-table-btn-block">
      <div class="smart-table-operate-block">
        <a-button @click="addAgent" type="primary" v-privilege="'agent:add'">
          <template #icon>
            <PlusOutlined />
          </template>
          新建
        </a-button>

        <a-button @click="confirmBatchDelete" danger :disabled="selectedRowKeyList.length === 0" v-privilege="'agent:batchDelete'">
          <template #icon>
            <DeleteOutlined />
          </template>
          批量删除
        </a-button>
      </div>
      <div class="smart-table-setting-block">
        <TableOperator v-model="columns" :tableId="null" :refresh="queryData" />
      </div>
    </a-row>
    <!---------- 表格操作行 end ----------->
    <a-table
      size="small"
      :dataSource="tableData"
      :columns="columns"
      rowKey="agentId"
      :scroll="{ x: 1200, y: yHeight }"
      bordered
      :loading="tableLoading"
      :pagination="false"
      :showSorterTooltip="false"
      :row-selection="{ selectedRowKeys: selectedRowKeyList, onChange: onSelectChange }"
      @change="onChange"
      @resizeColumn="handleResizeColumn"
    >
      <template #headerCell="{ column }">
        <SmartHeaderCell v-model:value="queryForm[column.filterOptions?.key || column.dataIndex]" :column="column" @change="queryData" />
      </template>
      <template #bodyCell="{ text, record, column }">
        <template v-if="column.dataIndex === 'agentName'">
          {{ text }}
        </template>
        <template v-if="column.dataIndex === 'ownerName'">
          {{ text }}
        </template>
        <template v-if="column.dataIndex === 'price'">
          ¥{{ text }}
        </template>
        <template v-if="column.dataIndex === 'description'">
          <span :title="text">{{ text ? (text.length > 50 ? text.substring(0, 50) + '...' : text) : '' }}</span>
        </template>
        <template v-if="column.dataIndex === 'linkUrl'">
          <a v-if="text" :href="text" target="_blank" style="color: #1890ff">{{ text.length > 30 ? text.substring(0, 30) + '...' : text }}</a>
          <span v-else>-</span>
        </template>
        <template v-if="column.dataIndex === 'iconFileUrl'">
          <a-image v-if="text" :src="text" :width="40" :height="40" :preview="false" />
          <span v-else>-</span>
        </template>
        <template v-if="column.dataIndex === 'status'">
          <span>{{ $smartEnumPlugin.getDescByValue('AGENT_STATUS_ENUM', text) }}</span>
        </template>
        <template v-if="column.dataIndex === 'action'">
          <div class="smart-table-operate">
            <a-button @click="editAgent(record)" type="link" v-privilege="'agent:update'">编辑</a-button>
            <a-button @click="deleteAgent(record)" danger type="link" v-privilege="'agent:delete'">删除</a-button>
          </div>
        </template>
      </template>
    </a-table>

    <div class="smart-query-table-page">
      <a-pagination
        showSizeChanger
        showQuickJumper
        show-less-items
        :pageSizeOptions="PAGE_SIZE_OPTIONS"
        :defaultPageSize="queryForm.pageSize"
        v-model:current="queryForm.pageNum"
        v-model:pageSize="queryForm.pageSize"
        :total="total"
        @change="queryData"
        :show-total="(total) => `共${total}条`"
      />
    </div>

    <AgentFormDrawer ref="formDrawer" @refresh="queryData" />
  </a-card>
</template>

<script setup>
  import AgentFormDrawer from './components/agent-form-drawer.vue';
  import { onMounted, reactive, ref } from 'vue';
  import { message, Modal } from 'ant-design-vue';
  import { SmartLoading } from '/@/components/framework/smart-loading';
  import { agentApi } from '/@/api/business/agent-api';
  import { PAGE_SIZE_OPTIONS } from '/@/constants/common-const';
  import { smartSentry } from '/@/lib/smart-sentry';
  import TableOperator from '/@/components/support/table-operator/index.vue';
  import SmartEnumSelect from '/@/components/framework/smart-enum-select/index.vue';
  import SmartHeaderCell from '/@/components/support/table-header-cell/index.vue';
  import { SearchOutlined, ReloadOutlined, PlusOutlined, DeleteOutlined } from '@ant-design/icons-vue';

  // ---------------------------- 表格列 ----------------------------

  const columns = ref([
    {
      title: '智能体名称',
      dataIndex: 'agentName',
      resizable: true,
      filterOptions: {
        type: 'input',
        key: 'searchWord',
      },
      width: 150,
    },
    {
      title: '拥有者',
      dataIndex: 'ownerName',
      resizable: true,
      filterOptions: {
        type: 'input',
        key: 'ownerName',
      },
      width: 120,
    },
    {
      title: '价格',
      dataIndex: 'price',
      resizable: true,
      sorter: true,
      width: 100,
    },
    {
      title: '说明',
      dataIndex: 'description',
      ellipsis: true,
      resizable: true,
      width: 200,
    },
    {
      title: '链接',
      dataIndex: 'linkUrl',
      ellipsis: true,
      resizable: true,
      width: 200,
    },
    {
      title: '图标',
      dataIndex: 'iconFileUrl',
      resizable: true,
      width: 80,
    },
    {
      title: '状态',
      dataIndex: 'status',
      resizable: true,
      filterOptions: {
        type: 'enum-select',
        enumName: 'AGENT_STATUS_ENUM',
        key: 'status',
      },
      width: 100,
    },
    {
      title: '创建时间',
      dataIndex: 'createTime',
      resizable: true,
      width: 150,
    },
    {
      title: '操作',
      dataIndex: 'action',
      resizable: true,
      fixed: 'right',
      width: 120,
    },
  ]);

  // ---------------------------- 查询数据表单和方法 ----------------------------

  const queryFormState = {
    searchWord: '',
    ownerName: '',
    status: undefined,
    pageNum: 1,
    pageSize: 10,
    sortItemList: [],
  };

  // 查询表单form
  const queryForm = reactive({ ...queryFormState });

  // 表格加载loading
  const tableLoading = ref(false);
  // 表格数据
  const tableData = ref([]);
  // 总数
  const total = ref(0);

  function handleResizeColumn(w, col) {
    columns.value.forEach((item) => {
      if (item.dataIndex === col.dataIndex) {
        item.width = Math.floor(w);
        item.dragAndDropFlag = true;
      }
    });
  }

  // 重置查询条件
  function resetQuery() {
    let pageSize = queryForm.pageSize;
    Object.assign(queryForm, queryFormState);
    queryForm.pageSize = pageSize;
    queryData();
  }

  // 搜索
  function onSearch() {
    queryForm.pageNum = 1;
    queryData();
  }

  // 查询数据
  async function queryData() {
    tableLoading.value = true;
    try {
      let queryResult = await agentApi.queryAgentList(queryForm);
      tableData.value = queryResult.data.list;
      total.value = queryResult.data.total;
    } catch (e) {
      smartSentry.captureError(e);
    } finally {
      tableLoading.value = false;
    }
  }

  onMounted(queryData);

  // ---------------------------- 添加/修改 ----------------------------
  const formDrawer = ref();

  function addAgent() {
    formDrawer.value.showDrawer();
  }

  function editAgent(record) {
    formDrawer.value.showDrawer(record);
  }

  // ---------------------------- 单个删除 ----------------------------

  function deleteAgent(record) {
    Modal.confirm({
      title: '提示',
      content: '确定要删除【' + record.agentName + '】吗?',
      okText: '删除',
      okType: 'danger',
      onOk() {
        singleDelete(record);
      },
      cancelText: '取消',
      onCancel() {},
    });
  }

  async function singleDelete(record) {
    try {
      SmartLoading.show();
      await agentApi.deleteAgent(record.agentId);
      message.success('删除成功');
      queryData();
    } catch (e) {
      smartSentry.captureError(e);
    } finally {
      SmartLoading.hide();
    }
  }

  // ---------------------------- 批量删除 ----------------------------

  // 选择表格行
  const selectedRowKeyList = ref([]);

  function onSelectChange(selectedRowKeys) {
    selectedRowKeyList.value = selectedRowKeys;
  }

  function confirmBatchDelete() {
    if (selectedRowKeyList.value.length === 0) {
      message.warning('请选择要删除的数据');
      return;
    }
    Modal.confirm({
      title: '提示',
      content: `确定要删除选中的${selectedRowKeyList.value.length}条数据吗?`,
      okText: '删除',
      okType: 'danger',
      onOk() {
        batchDelete();
      },
      cancelText: '取消',
      onCancel() {},
    });
  }

  async function batchDelete() {
    try {
      SmartLoading.show();
      await agentApi.batchDelete(selectedRowKeyList.value);
      message.success('删除成功');
      selectedRowKeyList.value = [];
      queryData();
    } catch (e) {
      smartSentry.captureError(e);
    } finally {
      SmartLoading.hide();
    }
  }

  function onChange(pagination, filters, sorter, { action }) {
    if (action === 'sort') {
      const { order, field } = sorter;
      let column = camelToUnderscore(field);
      let findIndex = queryForm.sortItemList.findIndex((e) => e.column === column);
      if (findIndex !== -1) {
        queryForm.sortItemList.splice(findIndex, 1);
      }
      if (order) {
        let isAsc = order !== 'ascend';
        queryForm.sortItemList.push({
          column,
          isAsc,
        });
      }
      queryData();
    }
  }

  function camelToUnderscore(str) {
    return str.replace(/([A-Z])/g, '_$1').toLowerCase();
  }

  // 动态设置表格高度
  const yHeight = ref(0);
  onMounted(() => {
    yHeight.value = window.innerHeight - 350;
    window.onresize = () => {
      yHeight.value = window.innerHeight - 350;
    };
  });
</script>

