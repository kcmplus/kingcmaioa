import { defHttp } from '@/utils/http/axios';

enum Api {
  Login = '/api/tenant/login',
  Logout = '/api/tenant/logout',
}

/**
 * @description: user login api
 */
export function loginApi(params) {
  return defHttp.post({ url: Api.Login, params });
}

/**
 * @description: user logout api
 */
export function doLogout() {
  return defHttp.get({ url: Api.Logout });
}
