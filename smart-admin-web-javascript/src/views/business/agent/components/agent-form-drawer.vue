<!--
  * 智能体表单抽屉
  *
  * @Author:    1024创新实验室
  * @Date:      2024-12-19
  * @Wechat:    zhuda1024
  * @Email:     lab1024@163.com
  * @Copyright  1024创新实验室 （ https://1024lab.net ），Since 2012
-->
<template>
  <a-drawer
    :title="form.agentId ? '编辑智能体' : '添加智能体'"
    :width="600"
    :open="visible"
    :body-style="{ paddingBottom: '80px' }"
    @close="onClose"
    destroyOnClose
  >
    <a-form ref="formRef" :model="form" :rules="rules" layout="vertical">
      <a-form-item label="智能体名称" name="agentName">
        <a-input v-model:value.trim="form.agentName" placeholder="请输入智能体名称" />
      </a-form-item>

      <a-form-item label="拥有者" name="ownerName">
        <a-input v-model:value.trim="form.ownerName" placeholder="请输入拥有者名称" />
      </a-form-item>

      <a-form-item label="价格" name="price">
        <a-input-number
          v-model:value="form.price"
          :min="0"
          :precision="2"
          style="width: 100%"
          placeholder="请输入价格"
        />
      </a-form-item>

      <a-form-item label="说明" name="description">
        <a-textarea v-model:value.trim="form.description" :rows="4" placeholder="请输入说明" />
      </a-form-item>

      <a-form-item label="链接" name="linkUrl">
        <a-input v-model:value.trim="form.linkUrl" placeholder="请输入链接URL" />
      </a-form-item>

      <a-form-item label="图标" name="iconFileId">
        <Upload
          accept=".jpg,.jpeg,.png,.gif,.svg"
          :maxUploadSize="2"
          buttonText="点击上传图标"
          :default-file-list="iconFileList"
          listType="picture-card"
          @change="iconFileChange"
        />
      </a-form-item>

      <a-form-item label="状态" name="status">
        <SmartEnumSelect
          width="100%"
          v-model:value="form.status"
          placeholder="请选择状态"
          enum-name="AGENT_STATUS_ENUM"
        />
      </a-form-item>
    </a-form>
    <div class="footer">
      <a-button style="margin-right: 8px" @click="onClose">取消</a-button>
      <a-button type="primary" @click="onSubmit">保存</a-button>
    </div>
  </a-drawer>
</template>

<script setup>
  import { message } from 'ant-design-vue';
  import _ from 'lodash';
  import { nextTick, reactive, ref } from 'vue';
  import { agentApi } from '/@/api/business/agent-api';
  import SmartEnumSelect from '/@/components/framework/smart-enum-select/index.vue';
  import Upload from '/@/components/support/file-upload/index.vue';
  import { SmartLoading } from '/@/components/framework/smart-loading';
  import { smartSentry } from '/@/lib/smart-sentry';
  import { AGENT_STATUS_ENUM } from '/@/constants/business/agent-const';

  // emit
  const emit = defineEmits(['refresh']);

  // ----------------------- 显示/隐藏 ---------------------

  const visible = ref(false); // 是否展示抽屉

  // 隐藏
  function onClose() {
    reset();
    visible.value = false;
  }

  // 显示
  function showDrawer(rowData) {
    Object.assign(form, formDefault);
    iconFileList.value = [];
    if (rowData && !_.isEmpty(rowData)) {
      Object.assign(form, rowData);
      // 处理图标文件
      if (rowData.iconFileId && rowData.iconFileUrl) {
        iconFileList.value = [
          {
            fileId: rowData.iconFileId,
            fileName: '图标',
            fileUrl: rowData.iconFileUrl,
          },
        ];
      }
    }
    visible.value = true;
  }

  // ----------------------- 表单 ---------------------

  const formRef = ref(); // 组件ref
  const formDefault = {
    agentId: undefined,
    agentName: undefined,
    ownerName: undefined,
    price: undefined,
    description: undefined,
    linkUrl: undefined,
    iconFileId: undefined,
    status: AGENT_STATUS_ENUM.ON_SALE.value,
  };

  let form = reactive(_.cloneDeep(formDefault));

  const rules = {
    agentName: [{ required: true, message: '请输入智能体名称' }],
    ownerName: [{ required: true, message: '请输入拥有者名称' }],
    price: [{ required: true, message: '请输入价格' }],
    status: [{ required: true, message: '请选择状态' }],
  };

  // 图标文件列表
  const iconFileList = ref([]);

  function iconFileChange(fileList) {
    if (fileList && fileList.length > 0) {
      form.iconFileId = fileList[0].fileId;
      iconFileList.value = fileList;
    } else {
      form.iconFileId = undefined;
      iconFileList.value = [];
    }
  }

  // 重置表单
  function reset() {
    Object.assign(form, formDefault);
    iconFileList.value = [];
    formRef.value?.resetFields();
  }

  // 提交表单
  async function onSubmit() {
    try {
      await formRef.value.validate();
      SmartLoading.show();
      try {
        if (form.agentId) {
          await agentApi.updateAgent(form);
          message.success('修改成功');
        } else {
          await agentApi.addAgent(form);
          message.success('添加成功');
        }
        emit('refresh');
        onClose();
      } catch (error) {
        smartSentry.captureError(error);
      } finally {
        SmartLoading.hide();
      }
    } catch (error) {
      message.error('参数验证错误，请仔细填写表单数据!');
    }
  }

  // 暴露方法
  defineExpose({
    showDrawer,
  });
</script>

<style lang="less" scoped>
  .footer {
    position: absolute;
    right: 0;
    bottom: 0;
    width: 100%;
    border-top: 1px solid #e9e9e9;
    padding: 10px 16px;
    background: #fff;
    text-align: right;
    z-index: 1;
  }
</style>

