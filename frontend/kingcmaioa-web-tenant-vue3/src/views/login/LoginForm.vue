<template>
  <Form class="enter-x" :model="formData" :rules="getFormRules" ref="formRef" v-show="getShow">
    <FormItem name="account" class="enter-x">
      <p class="title">账户</p>
      <Input v-model:value="formData.account" placeholder="请输入账户" size="large" class="fix-auto-fill" />
    </FormItem>
    <FormItem name="password" class="enter-x">
      <p class="title">密码</p>
      <InputPassword visibilityToggle v-model:value="formData.password" placeholder="请输入密码" size="large" />
    </FormItem>
    <FormItem class="enter-x login-btn">
      <Button type="primary" size="large" block @click="handleLogin" :loading="loading">
        {{ t('sys.login.loginButton') }}
      </Button>
    </FormItem>
  </Form>
</template>
<script lang="ts" setup>
  import { reactive, ref, unref, computed } from 'vue';
  import { Form, Input, Button } from 'ant-design-vue';
  import { useI18n } from '@/hooks/web/useI18n';
  import { useMessage } from '@/hooks/web/useMessage';
  import { useUserStore } from '@/store/modules/user';
  import { LoginStateEnum, useLoginState, useFormRules, useFormValid } from './useLogin';
  import { onKeyStroke } from '@vueuse/core';
  import { isString } from '@/utils/is';
  import md5 from 'crypto-js/md5';

  const FormItem = Form.Item;
  const InputPassword = Input.Password;
  const { t } = useI18n();
  const { createMessage } = useMessage();
  const userStore = useUserStore();

  const { getLoginState } = useLoginState();
  const { getFormRules } = useFormRules();

  const formRef = ref();
  const loading = ref(false);

  const formData = reactive({
    account: '',
    password: '',
  });

  const { validForm } = useFormValid(formRef);

  onKeyStroke('Enter', handleLogin);

  const getShow = computed(() => unref(getLoginState) === LoginStateEnum.LOGIN);

  async function handleLogin() {
    const data = await validForm();
    if (!data) return;
    try {
      loading.value = true;
      await userStore.login({
        account: data.account,
        password: md5(data.password).toString(),
      });
    } catch (error) {
      if (isString(error)) createMessage.error(error);
      loading.value = false;
    }
  }
</script>
