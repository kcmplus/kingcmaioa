export const openDataProps = {
  detailed: { default: false, type: Boolean },
  disabled: { default: false, type: Boolean },
  placeholder: { default: '系统自动生成', type: String },
  /**
   * currUser - 当前用户
   * currTime - 当前时间
   * currOrganize - 所属组织
   * currPosition - 所属岗位
   */
  type: { default: 'currUser', type: String },
  /** 创建人员展示名可能是字符串，兼容接口偶发对象 */
  value: { default: '', type: [String, Number, Object] as any },
  /** 创建人员等：原始用户 id，用于拉取头像 */
  userId: { default: '', type: [String, Number] as any },
};
