

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for base_app_protocols
-- ----------------------------
DROP TABLE IF EXISTS `base_app_protocols`;
CREATE TABLE `base_app_protocols`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_protocol` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '协议类型(OIDC,OAuth2.0)',
  `f_config_data` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '协议内容',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '协议配置' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_app_protocols
-- ----------------------------
INSERT INTO `base_app_protocols` VALUES ('768086197066011141', '768085549729714693', 'oidc', '{\"grantTypes\":[\"authorization_code\"],\"responseTypes\":[\"code\",\"code-id_token\",\"id_token\"],\"idTokenSigned\":\"RS256\",\"tokenObtain\":\"client_secret_post\",\"tokenIntrospection\":\"client_secret_post\",\"tokenRevocation\":\"client_secret_post\",\"authorizationCodeExpire\":5,\"idTokenExpire\":5,\"accessTokenExpire\":1440,\"refreshTokenExpire\":5,\"rotateRefreshToken\":1,\"rotateRefreshTokenExpire\":1,\"skipImplicitRules\":1,\"rsaKey\":\"{\\\"privateKey\\\":\\\"MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQC/jw9XImUcWte4vU9nJtu6NT0LiCgAzXPEzTXBKPC7Y8IgPSSWuM+GHI54X7hJqbpq6/KVXzVRdYtCUIFouPNUKt+IAPAV9FXZRKas9Q0rYyYjNm0XCS7WBhIeakj0hOYLnvxCKnYUCCffEOdjKq9C6ZK6MWVLO/0amKEJTjdQux3oy9JOSUy+PytXTQaHsqT0Tq2rR9pJRgFOnaCgcHQmyuvMiuchtl+DxMp8EcgNBLDN2fnrAB+x39/5CXpqfCbOdHE5fd8T/wgtbJghqusjhcf9MMU0RQJpCwB/62vF+sj2W2xGL3INLJxmIVJR3xp9oH3Pnr/tvkxld9DBP445AgMBAAECggEAHYhI+WpGU9eGhAb9n53MSNot2eIJJsyF8Vyg0bGF4aH42v8KLcl6xwaOiWzabNLjuFm9eb1mqzMXv+bI+LPw4bRFZ4KbgQr9FETC/I3AFMURq2KX8XH7PEhN0U4aBsaZb8e4RNwmfaKfQQLqZW2+fO6lLhrw7qcmN4w54YUjPokB9+mksSkIRiRjEUPb6OGp2kkYxlw2iukf5VKilOBhRG2/ndKa5X/Zngbt1Ee26vTYRVya5L5mekg6xSmWNYnGCwCsHHOp3kCAJ+xw/CbvlT0iLjw62Z2fbD2LCt4oQKtfH312dDFvOW8JAOKJlWBuFhNOlSMFs9qIF9xD6bBPnQKBgQDzL6jwDSwwjeFk2clWQReH6efNqpzNsaMQayRQiJVr+F9bbAjX2iYrcZZuWqmMIuEHIHbgnAVI7dCwCn8yrGJFF1pZ23wVFWeFfvtnf0Y/jRiRS9TQZ9MCL6j63gsSeySv1N5YtWjaGPlWT8BG31IvAJlakBQJar40s7lT2Ds6NQKBgQDJpv+WJyZvk0jiy1oX34uYSB44Ie+lRU47L0giy+O4DRn4j7sYJra7XJn1J7VrKF3x8jsxWDhvKGBdtl8SLt1K0B+Kzm1cxK5Kd3II5aPWCrfykiinGZJ9Cc6VnOFAZYt6sEe2JmG0BkJTXBl314TBhG3U1mpa69Bqb3jaxdSkdQKBgQDvGrw7EmiRcN7dXvkD8solG0mMQSUdZXwT55R0DmcEGtf/NpDXUqlW677h0AiGPcENVdEsdJsJorIedKOt+ipBDn4KfbBZtorrife8Qjqav6sZKPsc0gh5TM0TpAA08pkWvPDFPdDTJ9z4DT/bLzZJ+ofNsH3S6H4NqWwd0SwixQKBgCBWpbpgwOs3xYKJdgNKGErtldsOpi3s9WTMalcaN4S2pSmVcz2mR7u4WABWw+NRb+9zF0cMjNBWu02MB6cU2Ow8gDJ0dFliOUk76o++tA2JXoKKKfbSRQnEXtrjc8QuBLZCOt3dPeHu9wgDRxpO971JDYwKbrfyBVRsWAdNnpJZAoGBAKVmauFz1cwFmoQ+/fqozmUr0TWfg/QQ8MNnhyblW9uq56qxCGhorw3khhD2Fzh276uGd1RSNfttPYXf6PAHQcfwGqbJRQGi/qsxAaxYxuGHE/8nXHc+44mPUe7MzajCeOxckmFhcDkSG1s9gxlym3jGWek+DTsao1X0cozYpp1F\\\",\\\"publicKey\\\":\\\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAv48PVyJlHFrXuL1PZybbujU9C4goAM1zxM01wSjwu2PCID0klrjPhhyOeF+4Sam6auvylV81UXWLQlCBaLjzVCrfiADwFfRV2USmrPUNK2MmIzZtFwku1gYSHmpI9ITmC578Qip2FAgn3xDnYyqvQumSujFlSzv9GpihCU43ULsd6MvSTklMvj8rV00Gh7Kk9E6tq0faSUYBTp2goHB0JsrrzIrnIbZfg8TKfBHIDQSwzdn56wAfsd/f+Ql6anwmznRxOX3fE/8ILWyYIarrI4XH/TDFNEUCaQsAf+trxfrI9ltsRi9yDSycZiFSUd8afaB9z56/7b5MZXfQwT+OOQIDAQAB\\\"}\"}', '2025-12-09 14:40:22', '349057407209541', '2025-12-09 16:57:27', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_app_protocols` VALUES ('768086197066011142', '768085549729714693', 'oauth2', '{\"grantTypes\":[\"authorization_code\"],\"tokenIntrospection\":\"client_secret_post\",\"tokenRevocation\":\"client_secret_post\"}', '2025-12-09 14:40:22', '349057407209541', '2025-12-09 16:57:27', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_app_protocols` VALUES ('784332032875432517', '784331251619203653', 'oidc', '{\"grantTypes\":[\"authorization_code\"],\"responseTypes\":[\"code\"],\"idTokenSigned\":\"HS256\",\"tokenObtain\":\"client_secret_post\",\"tokenIntrospection\":\"client_secret_post\",\"tokenRevocation\":\"client_secret_post\",\"rotateRefreshToken\":0,\"rotateRefreshTokenExpire\":0,\"skipImplicitRules\":0,\"authorizationCodeExpire\":5,\"idTokenExpire\":5,\"accessTokenExpire\":5,\"refreshTokenExpire\":5,\"rsaKey\":\"{\\\"privateKey\\\":\\\"MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCvrMQ+vjwdJmi9dqmNYnHrESNeHlccu1xBYMK9et7HTEFwFcuPFGd5vzTSzTiC7qiqpyavuKBfgDad481uCe9pFwFqsH2fCaqm4bzgDUTzJYEyQQ1LkjnuSze/wxy2vIQ3QaCrgILexUgiobdXZN5QTCt3TT3X37pezZ9pjG07hFnvLZUdzgXr2tNEcJRm/kRtCv7VW6Tg5m4ebWHO9UkZG4bhjWn6CXGwKZnMMk0neXobyIMsU/qwl1sPIWjB7q+L6vW4ZWzBywYr7z6OmFSolTC98CROGFC6acOn9F9pwFMtvVr6xXBXmIy4HxpphFVX2MXSmuGuPaNU2gxXaojVAgMBAAECggEAU5Zh3fTIR5px9cxTSpmP2KhT6sGG833WnKj8oAmpnKyU6k8EhzTPM2eeK7tH60zBZkmYJ74yWJ553lB4+6Wwi5FNtET70MNZtoPsSbMmnoa23YGEYPPXqqGRiiW9MNmsE1qfp1rDaln2Q7wsr2GoQg6sE9zl0yR52gf+lMsjYlCB2/PEK6RoTHn44hdj9QsW5y07X7oxZ4iN8SXK+2cNRFfvkAH/s6lMTnnqRZZVqZcreiAXI8LGjW0MxKvg6NUw39CCKGMtO8HMNRfsbg0CxrIjQSj+hUPs/eSBZ8FYaWcAVvFR843uH1FdlbSwkWED7we6nHL0/qUQXyoUm5L01QKBgQDFEyNv7pVILYFawgBnJZANg20cXC5NiCvcMNla9NSz3KS6G9DOoUG9tIkokbZpE8FrZryAJiSLKKFqyNum8+76/pn1HPvGzpa86uDpqadIv6B5Ea9dsSt4hrTuCaXiwe37EGXlVR82ag0Km0fS8AY3ksA7PUuBZIaY4rTBqR0vzwKBgQDkM5kdTMV+yxSSo+HBl2BfoUfkjPtzS1j0N0DcyNI3gQEds//YiSasB5gxl3oynFYZlR+St9Ev1t/pHjZolclxNWelCb0gZ6xxMdnJLvr5LZbCTUYsEsU022ZbPnHzd4u6MfeKGSSZbZxY0Vn1FzXxcAwS6ytsMfS4KtmLKXMiGwKBgQCwmLjNqabd+eELWgMQawmOAnJ40mWvllFvS9rJ9dDQp+x41Uokjz4g57FsyD4EJO7S9kn+L6/Zf3w9+2VRUw+YnSOLEQDRIvjSq0sGN7+uogED3IQf2g5RP6zMDZs3+n3t18DnY4LHuPqcwY74B5wamodlzkRl25X9VFGTpJ6B4wKBgGGQGc8oCmuqAVKsVBGDWYWpG2aAS+S/+vj2QnniNdXbBpIfaau2/1yfJpdVLr5CjqEDW2tLwViVokc1ToeqOmR3M6egoUYgbN48NONJfa1Yq1LI3M5s+/kcMAeki+1OV+O0ByP4megqr6RdZPtfAAYIJHFWL8tjFEBEuZtAjmOvAoGAenl7XWTax92Ey4nhEp2T7CbNvoh3NBnTpIDtT61DznS7aQZrYVkO8DLvIXtuNL6QTiMkF/OjrOpLdVUTnqsqeZeNk9wLdi44PmJYgogjD9qChPUJCdysU1gsAKWqsMeBTqd8uBKcC2cuNCcozyPBMOeBE88N5WfX+Q4g6AMdr08=\\\",\\\"publicKey\\\":\\\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAr6zEPr48HSZovXapjWJx6xEjXh5XHLtcQWDCvXrex0xBcBXLjxRneb800s04gu6oqqcmr7igX4A2nePNbgnvaRcBarB9nwmqpuG84A1E8yWBMkENS5I57ks3v8MctryEN0Ggq4CC3sVIIqG3V2TeUEwrd00919+6Xs2faYxtO4RZ7y2VHc4F69rTRHCUZv5EbQr+1Vuk4OZuHm1hzvVJGRuG4Y1p+glxsCmZzDJNJ3l6G8iDLFP6sJdbDyFowe6vi+r1uGVswcsGK+8+jphUqJUwvfAkThhQumnDp/RfacBTLb1a+sVwV5iMuB8aaYRVV9jF0prhrj2jVNoMV2qI1QIDAQAB\\\"}\"}', '2026-01-23 10:35:31', '349057407209541', '2026-01-23 10:35:36', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_app_protocols` VALUES ('784332032875432518', '784331251619203653', 'oauth2', '{\"grantTypes\":[\"authorization_code\"],\"tokenIntrospection\":\"client_secret_post\",\"tokenRevocation\":\"client_secret_post\"}', '2026-01-23 10:35:31', '349057407209541', '2026-01-23 10:35:37', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_app_protocols` VALUES ('784332198059706949', '784331189832911429', 'oidc', '{\"grantTypes\":[\"authorization_code\"],\"responseTypes\":[\"code\"],\"idTokenSigned\":\"HS256\",\"tokenObtain\":\"client_secret_post\",\"tokenIntrospection\":\"client_secret_post\",\"tokenRevocation\":\"client_secret_post\",\"rotateRefreshToken\":0,\"rotateRefreshTokenExpire\":0,\"skipImplicitRules\":0,\"authorizationCodeExpire\":5,\"idTokenExpire\":5,\"accessTokenExpire\":5,\"refreshTokenExpire\":5,\"rsaKey\":\"{\\\"privateKey\\\":\\\"MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDAdeAyPjs/Q4eJ8NqZq7IRIDTRLl91FoK+6kj20jKZLVQhFprp83hmUWYPlKdZ0L7drSFynqGwXTuHIvMA28mG8vnTZ7Rm6XaXNIZTXWDWGW28if8M0vhAzSEYtCv96cb7e3D7I0Q0XBR0oqruwmmiOsAD/55l0e/nOO4tlxfm5rI+OgywflRSMgRjtZmd6uZVJrQS5CIfTG6cZcwC1a6YHgbI+XAPR4L4u1mcoeTRFQWe/0VKXWrGukPk3JuzgKgG6BNPjMYOGGa03dEJh/qDW7mZ6Jla0iauClTwZbCqtAxU6NAKPDnwvSYeytrF6d+sZzhqGLsMHamOpJ0RLjinAgMBAAECggEAEYMoUVS5o2S2UpDoneRc9uiipbNohYj01gEPfpYF0KD/72V/1xs2W2kQtl46aWvF0k9MpIIBXcDosmqLCLWhvXZ30Qq2BEnou+glnjRNpBhQP0BMmugfesCvlZs0suKwyR/5rysNq7itNn0OvLGoAautiS+bRCc5gyVPrDT8Ecsc+IEnQ3a29XXe2xsj05NCW663wWreZSWYqZjG9wo4jrdAIW7WTcjSehwjDNL2PfUMkNw/ji9UtLWcF1DTzagb7pRwekYE4eY40RzTy+ry5KC/rcqj7q4Nut4kHQIlPuHNqwn9NMblZczROwaLQ7xc07Am+SAK/SjmTZ3yeDQe4QKBgQDr7nx3c95cVb1q7hAj4QNh9ZetzoezwJv8lGewtWV2Gxhyexn7m5jG/dJL6qR85GP3z2gie+KPQw3rZHy/xmJN4Rk9mORc0Ui3lbTBGO/9i9k9lV7jyx7ZMi0Q0UQFnER8Nl9OA6/IZc5LZkPCuuTBZzjaaRoCyo1IUEFfZ8Ea/wKBgQDQ1Mla/6NT4BYzBIOmKOVQ9gzb9jtplvvdlrZyxWNqnivV7XhSdDw3k14r2PC133FTKNGzsAxR6SwnaH6/oSqlwk+pjUgWBBj54BlBBMRXiV6Gf3G88hgjvvQelLefZJBHpcc6s7D0TZ8E+D55ZN9CYrtCrMDW/7c18vcHBWIqWQKBgBFFznr4Uqkz5cA0WZ4m1RaQ4l/pJOo2CbV+L/Ex9pGk/i8zb/2JsK+w2XqRXSV/mwoDdz4/D6EpaZV4L+HiZkQJXM2zqdRZxhcasLcKWleXq3nku6O1tTZ1g/MdPvuiKylk2alef7oOKgI/JGrXP/Qg2Hq1AyB9L8bBiWewsuSFAoGAN9LZ7KBvmalKZeLsCkveWREdCOO+qBA7TdXO+ck4NTUJBMvRIUF/I2AaiWAZoJSVZ6R+wijqci8BpZsyXqmHi/3wa6OfxHrd7lXwikfq8HeBNDT3Q4n31/5gpZgdqdcpFm4DXvbP886YFq0BjlPftpBL/JvPhOmgoSRM0qymvCkCgYEAsjTmrEJI/wCUEGe8rAMCFCy2xWCqdBOtzxbIKjwJXXa1uzMs0PXtTES5/TqbjPrzXNYCWotwrs16mFEgSPhn8J1HF6zcbW3sVPJYrtvknbn/3EqCAw4qr2N84D11WdAzwH6pLFHakyrUMKTN/wxdpt0YChmK58ZEWPvFIsfv9G0=\\\",\\\"publicKey\\\":\\\"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwHXgMj47P0OHifDamauyESA00S5fdRaCvupI9tIymS1UIRaa6fN4ZlFmD5SnWdC+3a0hcp6hsF07hyLzANvJhvL502e0Zul2lzSGU11g1hltvIn/DNL4QM0hGLQr/enG+3tw+yNENFwUdKKq7sJpojrAA/+eZdHv5zjuLZcX5uayPjoMsH5UUjIEY7WZnermVSa0EuQiH0xunGXMAtWumB4GyPlwD0eC+LtZnKHk0RUFnv9FSl1qxrpD5Nybs4CoBugTT4zGDhhmtN3RCYf6g1u5meiZWtImrgpU8GWwqrQMVOjQCjw58L0mHsraxenfrGc4ahi7DB2pjqSdES44pwIDAQAB\\\"}\"}', '2026-01-23 10:36:10', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_app_protocols` VALUES ('784332198059706950', '784331189832911429', 'oauth2', '{\"grantTypes\":[\"authorization_code\"],\"tokenIntrospection\":\"client_secret_post\",\"tokenRevocation\":\"client_secret_post\"}', '2026-01-23 10:36:10', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_app_resources
-- ----------------------------
DROP TABLE IF EXISTS `base_app_resources`;
CREATE TABLE `base_app_resources`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_resource_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '资源id',
  `f_status` int NULL DEFAULT NULL COMMENT '审核状态(0-待审核，1-已通过，2-已拒绝)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用资源关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_app_resources
-- ----------------------------

-- ----------------------------
-- Table structure for base_app_rule
-- ----------------------------
DROP TABLE IF EXISTS `base_app_rule`;
CREATE TABLE `base_app_rule`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_rule_json` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '规则json',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用同步规则' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_app_rule
-- ----------------------------

-- ----------------------------
-- Table structure for base_app_user_relation
-- ----------------------------
DROP TABLE IF EXISTS `base_app_user_relation`;
CREATE TABLE `base_app_user_relation`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '系统用户id',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_app_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用用户id',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '身份关联' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_app_user_relation
-- ----------------------------
INSERT INTO `base_app_user_relation` VALUES ('786204244289002885', '349057407209541', '784331251619203653', '786204226333187461', '2026-01-28 14:35:01', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_app_user_relation` VALUES ('786204244326751621', '349057407209541', '784331189832911429', '786204226333187462', '2026-01-28 14:35:01', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_app_users
-- ----------------------------
DROP TABLE IF EXISTS `base_app_users`;
CREATE TABLE `base_app_users`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账号',
  `f_full_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `f_phone` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `f_email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `f_open_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'openId',
  `f_approval` int NULL DEFAULT 0 COMMENT '是否授权(0-未授权，1-已授权)',
  `f_approval_time` datetime NULL DEFAULT NULL COMMENT '授权时间',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用成员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_app_users
-- ----------------------------
INSERT INTO `base_app_users` VALUES ('786204226333187461', '784331251619203653', 'admin', '管理员', '15650002365', '5555556@163.com', 'sj1SamHA0Hzll0pJe1wamXFxg8PfqU5x', 0, NULL, '2026-01-28 14:34:57', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_app_users` VALUES ('786204226333187462', '784331189832911429', 'admin', '管理员', '15650002365', '5555556@163.com', 'P0K4qhavbbaTgeRdUcz9ANXI2QMnABRv', 0, NULL, '2026-01-28 14:34:57', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_app_visit
-- ----------------------------
DROP TABLE IF EXISTS `base_app_visit`;
CREATE TABLE `base_app_visit`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '自然主键',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  `f_sort_code` bigint NULL DEFAULT NULL,
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用访问次数' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_app_visit
-- ----------------------------

-- ----------------------------
-- Table structure for base_authorize
-- ----------------------------
DROP TABLE IF EXISTS `base_authorize`;
CREATE TABLE `base_authorize`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_item_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目类型',
  `f_item_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目主键',
  `f_object_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象类型',
  `f_object_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象主键',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE,
  INDEX `i_ba_foi`(`f_object_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作权限' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_authorize
-- ----------------------------
INSERT INTO `base_authorize` VALUES ('2004366742406696960', 'user', '349057407209541', 'role', '666911261245571846', NULL, '2025-12-26 09:40:45', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('2004366773184499712', 'user', '349057407209541', 'role', '666911261245571845', NULL, '2025-12-26 09:40:53', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850605006277', 'module', '643238393594001', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850630172101', 'module', '643238393594002', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850655337925', 'module', '643238393594003', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850680503749', 'module', '643238393594004', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850693086661', 'module', '643238393594005', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850718252485', 'module', '643238393594006', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850739224005', 'module', '643238393594007', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850764389829', 'module', '643238393594008', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850806332869', 'module', '643238393594009', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850823110085', 'module', '643238393594010', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850848275909', 'module', '643238393594011', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850865053125', 'module', '643238393594012', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850894413253', 'module', '643238393594013', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850915384773', 'module', '643238393594014', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850936356293', 'module', '643238393593938', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850957327813', 'module', '643238393593939', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204850982493637', 'module', '643238393593941', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851007659461', 'module', '643238393593942', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851024436677', 'module', '643238393593946', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851045408197', 'module', '643238393593944', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851062185413', 'module', '643238393593948', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851083156933', 'module', '643238393593950', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851116711365', 'module', '643238393593951', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851137682885', 'module', '643238393593952', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851154460101', 'module', '643238393593957', 'role', '666911261245571844', NULL, '2026-01-28 14:37:25', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851171237317', 'module', '643238393593959', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851183820229', 'module', '643238393593967', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851204791749', 'module', '643238393593968', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851229957573', 'module', '643238393593969', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851242540485', 'module', '643238393593970', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_authorize` VALUES ('786204851259317701', 'module', '643238393593971', 'role', '666911261245571844', NULL, '2026-01-28 14:37:26', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_home_data
-- ----------------------------
DROP TABLE IF EXISTS `base_home_data`;
CREATE TABLE `base_home_data`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '自然主键',
  `f_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '键',
  `f_value` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '值',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '首页数据' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_home_data
-- ----------------------------

-- ----------------------------
-- Table structure for base_message
-- ----------------------------
DROP TABLE IF EXISTS `base_message`;
CREATE TABLE `base_message`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_type` int NULL DEFAULT NULL COMMENT '类型(1-公告 2-流程 3-系统 4-日程)',
  `f_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `f_flow_type` int NULL DEFAULT NULL COMMENT '流程类型(1:审批 2:委托)',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `f_is_read` int NULL DEFAULT NULL COMMENT '是否阅读',
  `f_read_time` datetime NULL DEFAULT NULL COMMENT '阅读时间',
  `f_read_count` int NULL DEFAULT NULL COMMENT '阅读次数',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_body_text` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '内容',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  `f_system_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '系统分类(0-通用,1-管理系统,2-开放平台,3-服务系统)',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息实例' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_message
-- ----------------------------

-- ----------------------------
-- Table structure for base_module
-- ----------------------------
DROP TABLE IF EXISTS `base_module`;
CREATE TABLE `base_module`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_parent_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上级id',
  `f_type` int NULL DEFAULT NULL COMMENT '类型(1-目录 2-正文)',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码（Key）',
  `f_system_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '平台分类（WEB，APP）',
  `f_url_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '功能地址',
  `f_page_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '页面地址',
  `f_icon` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单图标',
  `f_link_target` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '链接目标',
  `f_property_json` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展属性',
  `f_module_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关联功能id',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用菜单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_module
-- ----------------------------
INSERT INTO `base_module` VALUES ('643238393593938', '-1', 1, '系统管理', 'systemCenter', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-system', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593939', '643238393593938', 1, '用户权限', 'permission', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-permission', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593941', '643238393593939', 2, '用户管理', 'permission.user', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/user', 'permission/user', 'icon-ym icon-ym-user', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593942', '643238393593939', 2, '角色管理', 'permission.role', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/role', 'permission/role', 'icon-ym icon-ym-role', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593944', '643238393593939', 2, '权限管理', 'permission.auth', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/auth', 'permission/auth', 'icon-ym icon-ym-authorize', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593946', '643238393593939', 2, '菜单管理', 'permission.menu', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'permission/menu', 'permission/menu', 'icon-ym icon-ym-route-menu', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593948', '643238393593938', 1, '消息中心', 'msgCenter', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-msgCenter', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593950', '643238393593948', 2, '消息模板', 'msgCenter.msgTemplate', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgTemplate', 'msgCenter/msgTemplate', 'icon-ym icon-ym-msgTemplate', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593951', '643238393593948', 2, '发送配置', 'msgCenter.sendConfig', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/sendConfig', 'msgCenter/sendConfig', 'icon-ym icon-ym-route-sendConfig', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593952', '643238393593948', 2, '消息监控', 'msgCenter.monitor', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'msgCenter/msgMonitor', 'msgCenter/msgMonitor', 'icon-ym icon-ym-route-msgMonitor', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593957', '643238393593938', 1, '系统设置', 'sysConfig', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-sysConfig', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593959', '643238393593957', 2, '系统策略', 'sysConfig.strategy', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysConfig/strategy', 'sysConfig/strategy', 'icon-ym icon-ym-route-strategy', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593967', '643238393593938', 1, '系统日志', 'sysLog', '309228585019769285', NULL, 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', '', '', 'icon-ym icon-ym-route-sysLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593968', '643238393593967', 2, '登录日志', 'sysLog.loginLog', '309228585019769285', NULL, 1, 0, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/loginLog', 'sysLog/loginLog', 'icon-ym icon-ym-route-loginLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593969', '643238393593967', 2, '请求日志', 'sysLog.requestLog', '309228585019769285', NULL, 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/requestLog', 'sysLog/requestLog', 'icon-ym icon-ym-route-requestLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593970', '643238393593967', 2, '操作日志', 'sysLog.operateLog', '309228585019769285', NULL, 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/operateLog', 'sysLog/operateLog', 'icon-ym icon-ym-route-operateLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393593971', '643238393593967', 2, '异常日志', 'sysLog.errorLog', '309228585019769285', NULL, 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'sysLog/errorLog', 'sysLog/errorLog', 'icon-ym icon-ym-route-errorLog', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594001', '-1', 1, '应用管理', 'appCenter', '309228585019769285', '', 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-route-appCenter', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594002', '643238393594001', 2, '应用申请', 'appCenter.appApply', '309228585019769285', '', 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appApply', 'appCenter/appApply', 'icon-ym icon-ym-webForm', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594003', '643238393594001', 2, '应用审核', 'appCenter.appExamine', '309228585019769285', '', 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appExamine', 'appCenter/appExamine', 'icon-ym icon-ym-route-appExamine', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594004', '643238393594001', 2, '应用管理', 'appCenter.appManage', '309228585019769285', '', 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appManage', 'appCenter/appManage', 'icon-ym icon-ym-route-appManage', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594005', '643238393594001', 2, '应用资源', 'appCenter.appResource', '309228585019769285', '', 1, 4, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/appResource', 'appCenter/appResource', 'icon-ym icon-ym-route-appResource', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594006', '643238393594001', 2, '资源审核', 'appCenter.resExamine', '309228585019769285', '', 1, 5, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/resExamine', 'appCenter/resExamine', 'icon-ym icon-ym-route-resource', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594007', '643238393594001', 2, '授权数据', 'appCenter.authData', '309228585019769285', '', 1, 6, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'appCenter/authData', 'appCenter/authData', 'icon-ym icon-ym-route-appAuth', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594008', '-1', 1, '身份管理', 'identity', '309228585019769285', '', 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-id-manager', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594009', '643238393594008', 2, '用户同步', 'identity.userSync', '309228585019769285', '', 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'identity/userSync', 'identity/userSync', 'icon-ym icon-ym-userSync', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594010', '643238393594008', 2, '身份关联', 'identity.idRelation', '309228585019769285', '', 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'identity/idRelation', 'identity/idRelation', 'icon-ym icon-ym-generator-link', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594011', '-1', 1, '配置管理', 'integrationCenter', '309228585019769285', '', 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', NULL, NULL, 'icon-ym icon-ym-route-integrationCenter', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594012', '643238393594011', 2, '短信服务', 'integrationCenter.sms', '309228585019769285', '', 1, 1, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/sms', 'integrationCenter/sms', 'icon-ym icon-ym-route-sms', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594013', '643238393594011', 2, '邮件服务', 'integrationCenter.email', '309228585019769285', '', 1, 2, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/email', 'integrationCenter/email', 'icon-ym icon-ym-route-email', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');
INSERT INTO `base_module` VALUES ('643238393594014', '643238393594011', 2, '社交服务', 'integrationCenter.social', '309228585019769285', '', 1, 3, '2025-02-08 12:00:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, 'Web', 'integrationCenter/social', 'integrationCenter/social', 'icon-ym icon-ym-thumb-mode', '_self', '{\"moduleId\":\"\",\"iconBackgroundColor\":\"\",\"isTree\":0}', NULL, '0');

-- ----------------------------
-- Table structure for base_msg_account
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_account`;
CREATE TABLE `base_msg_account`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `f_channel` int NULL DEFAULT NULL COMMENT '渠道',
  `f_sms_signature` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '短信签名',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用ID',
  `f_app_secret` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用Secret',
  `f_end_point` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'EndPoint（阿里云）',
  `f_sdk_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'SDK AppID（腾讯云）',
  `f_app_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'AppKey（腾讯云）',
  `f_zone_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地域域名（腾讯云）',
  `f_zone_param` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地域参数（腾讯云）',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '租户id',
  `f_smtp_server` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'SMTP服务器',
  `f_smtp_port` int NULL DEFAULT NULL COMMENT 'SMTP端口',
  `f_smtp_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'SMTP用户',
  `f_smtp_password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'SMTP密码',
  `f_ssl_link` int NULL DEFAULT NULL COMMENT 'SSL安全链接',
  `f_addressor_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发件人昵称',
  `f_enterprise_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `f_agent_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `f_webhook_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `f_webhook_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `f_approve_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `f_bearer` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `f_user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `f_password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`f_id`, `f_tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '账号配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_msg_account
-- ----------------------------
INSERT INTO `base_msg_account` VALUES ('742738850631203526', '3', '默认短信配置', 'sadsa', 1, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, 1, '2025-09-30 15:59:03', '349057407209541', '2025-12-25 18:29:05', '349057407209541', NULL, NULL, NULL, '0', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `base_msg_account` VALUES ('773928009202664389', '2', '默认邮箱配置', 'emailConfigCode', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, NULL, 1, '2025-12-25 17:33:38', '349057407209541', '2026-01-07 10:44:29', '349057407209541', NULL, NULL, NULL, '0', 'smtp.qq.com', 587, NULL, NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for base_msg_monitor
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_monitor`;
CREATE TABLE `base_msg_monitor`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_account_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账号id',
  `f_account_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账号名称',
  `f_account_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账号编码',
  `f_message_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息类型',
  `f_message_source` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息来源',
  `f_send_time` datetime NULL DEFAULT NULL COMMENT '发送时间',
  `f_message_template_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息模板id',
  `f_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `f_receive_user` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '接收人',
  `f_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '内容',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '租户id',
  PRIMARY KEY (`f_id`, `f_tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息监控表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_msg_monitor
-- ----------------------------

-- ----------------------------
-- Table structure for base_msg_send
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_send`;
CREATE TABLE `base_msg_send`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_template_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板类型',
  `f_tenant_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息发送配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_msg_send
-- ----------------------------

-- ----------------------------
-- Table structure for base_msg_send_template
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_send_template`;
CREATE TABLE `base_msg_send_template`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_send_config_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息发送配置id',
  `f_message_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息类型',
  `f_template_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息模板id',
  `f_account_config_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账号配置id',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '发送配置模板表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_msg_send_template
-- ----------------------------

-- ----------------------------
-- Table structure for base_msg_sms_field
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_sms_field`;
CREATE TABLE `base_msg_sms_field`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_template_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息模板id',
  `f_field_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '参数id',
  `f_sms_field` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '短信变量',
  `f_field` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '参数',
  `f_is_title` int NULL DEFAULT NULL COMMENT '是否标题',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '短信变量表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_msg_sms_field
-- ----------------------------

-- ----------------------------
-- Table structure for base_msg_template
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_template`;
CREATE TABLE `base_msg_template`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `f_message_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息类型',
  `f_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息标题',
  `f_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '消息内容',
  `f_template_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板编号',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_template_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模板类型',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息模板表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_msg_template
-- ----------------------------
INSERT INTO `base_msg_template` VALUES ('392696570841159173', '密码过期提醒', 'XTXXTX001', '1', '当前密码即将过期，请尽快修改', '当前密码即将过期，请尽快修改', '', '', 1, 0, '2023-02-07 17:36:00', '349057407209541', NULL, NULL, NULL, NULL, NULL, '1', '0');
INSERT INTO `base_msg_template` VALUES ('742741634634037957', '手机获取验证码', 'dsasd', '3', 'KINGCMAIOA信息技术', '您正在短信登录，验证码${code}，切勿将验证码泄露于他人，本条验证码有效期10分钟。', 'SMS_487240239', '', 1, 0, '2025-09-30 16:10:07', '349057407209541', '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, '0', '0');
INSERT INTO `base_msg_template` VALUES ('773899623986103109', '邮箱获取验证码', 'emailTemplateCode', '2', '统一认证服务系统获取验证码', '<p>【KINGCMAIOA信息技术】您正在通过邮箱获取验证码，验证码<span style=\"color: #3598db;\">{@code}</span>，切勿将验证码泄露于他人，本条验证码有效期1分钟。</p>', '', '通过邮箱获取验证码，用来登录系统、者重置密码，或执行其他需要邮箱验证码的操作。', 1, 0, '2025-12-25 15:40:51', '349057407209541', '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, '0', '0');

-- ----------------------------
-- Table structure for base_msg_template_param
-- ----------------------------
DROP TABLE IF EXISTS `base_msg_template_param`;
CREATE TABLE `base_msg_template_param`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',
  `f_template_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '消息模板id',
  `f_field` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '参数名称',
  `f_field_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '参数说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消息模板参数表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_msg_template_param
-- ----------------------------
INSERT INTO `base_msg_template_param` VALUES ('773823493153226757', '742741634634037957', '@appName', '应用名称', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('773823493153226758', '742741634634037957', '@appAccount', '账号', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('773823493153226759', '742741634634037957', '@appPwd', '密码', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('773823493153226760', '742741634634037957', '@appReason', '审批意见', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('773823493153226761', '742741634634037957', '@appLocation', '登录地址', 1, '2025-12-25 10:38:20', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('778543696374142085', '773899623986103109', '@appName', '应用名称', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('778543696374142086', '773899623986103109', '@appAccount', '账号', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('778543696374142087', '773899623986103109', '@appPwd', '密码', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('778543696374142088', '773899623986103109', '@appReason', '审批意见', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_msg_template_param` VALUES ('778543696374142089', '773899623986103109', '@appLocation', '登录地址', 1, '2026-01-07 11:14:44', '349057407209541', NULL, NULL, NULL, NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_role
-- ----------------------------
DROP TABLE IF EXISTS `base_role`;
CREATE TABLE `base_role`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_full_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色名称',
  `f_en_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色编号',
  `f_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色类型：user,Organize,Position',
  `f_property_json` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展属性',
  `f_global_mark` int NULL DEFAULT NULL COMMENT '是否系统：1是，其他不是',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统角色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_role
-- ----------------------------
INSERT INTO `base_role` VALUES ('666911261245571844', '管理员', 'manager', 'user', NULL, 1, '认证管理系统的管理员', 1, 0, '2025-03-05 10:07:07', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_role` VALUES ('666911261245571845', '开发者', 'developer', 'user', NULL, 1, '开放平台的用户', 1, 0, '2025-03-05 10:07:05', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_role` VALUES ('666911261245571846', '关联用户', 'user', 'user', NULL, 1, '认证服务系统的用户', 1, 0, '2025-03-05 10:07:06', '349057407209541', NULL, NULL, NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_socials_config
-- ----------------------------
DROP TABLE IF EXISTS `base_socials_config`;
CREATE TABLE `base_socials_config`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_provider` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '平台编码',
  `f_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '平台名称',
  `f_since` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '版本',
  `f_icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'icon',
  `f_logo` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'logo',
  `f_client_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  `f_client_secret` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用秘钥',
  `f_agent_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '企业ID',
  `f_create_fields` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建字段',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序码',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用描述',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '社交服务' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_socials_config
-- ----------------------------
INSERT INTO `base_socials_config` VALUES ('765226291040355901', 'wechat_open', '微信', 'v1.1.0', 'icon-ym icon-ym-logo-wechat', '/cdn/socials/wechat_open.png', '', '', '', '[\"account\",\"username\"]', 1, '2025-12-01 17:16:07', '349057407209541', '2026-01-19 17:21:00', '349057407209541', NULL, NULL, NULL, '0', '绑定微信后，用户可通过微信扫码登录统一认证系统。', 0);
INSERT INTO `base_socials_config` VALUES ('765226291040355902', 'qq', 'QQ', 'v1.1.0', 'icon-ym icon-ym-logo-qq', '/cdn/socials/qq.png', '', '', '', '[\"phone\",\"email\",\"account\",\"username\"]', 2, '2025-12-01 17:16:07', '349057407209541', '2025-12-16 14:44:50', '349057407209541', NULL, NULL, NULL, '0', '绑定QQ后，用户可通过QQ扫码登录统一认证系统。', 0);
INSERT INTO `base_socials_config` VALUES ('765226291040355903', 'wechat_enterprise', '企业微信', 'v1.10.0', 'icon-ym icon-ym-logo-wxWork', '/cdn/socials/wxWork.png', '', '', '', '[\"account\",\"email\",\"phone\",\"username\"]', 3, '2025-12-01 17:16:07', '349057407209541', '2026-01-14 15:48:28', '349057407209541', NULL, NULL, NULL, '0', '绑定企业微信后，您可在网页端扫码登录， 在企业微信应用内和小程序免登录， 并能实时接收小程序通知，沟通和协作将更加便捷。', 0);
INSERT INTO `base_socials_config` VALUES ('765226291040355904', 'dingtalk', '钉钉', 'v1.1.0', 'icon-ym icon-ym-logo-dingding', '/cdn/socials/dingtalk.png', '', '', '', '[\"account\",\"username\",\"phone\",\"email\"]', 4, '2025-12-01 17:16:07', '349057407209541', '2026-01-16 16:50:35', '349057407209541', NULL, NULL, NULL, '0', '绑定阿里钉钉后，您可在网页端扫码登录并能接收相关通知。', 0);
INSERT INTO `base_socials_config` VALUES ('765226291040355905', 'feishu', '飞书', '1.15.9', 'icon-ym icon-ym-logo-feishu', '/cdn/socials/feishu.png', '', '', '', '[\"username\",\"account\",\"phone\",\"email\"]', 5, '2025-12-01 17:16:07', '349057407209541', '2026-01-16 16:50:32', '349057407209541', NULL, NULL, NULL, '0', '绑定飞书后，用户可扫码登录统一认证系统。', 0);
INSERT INTO `base_socials_config` VALUES ('765226291040355906', 'github', 'Github', 'v1.1.0', 'icon-ym icon-ym-logo-github', '/cdn/socials/gitHub.png', '', '', '', '[\"account\",\"username\",\"email\",\"phone\"]', 6, '2025-12-01 17:16:07', '349057407209541', '2026-01-16 16:50:29', '349057407209541', NULL, NULL, NULL, '0', '绑定GitHub后，用户可扫码登录统一认证系统。', 0);

-- ----------------------------
-- Table structure for base_socials_users
-- ----------------------------
DROP TABLE IF EXISTS `base_socials_users`;
CREATE TABLE `base_socials_users`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `f_social_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方类型',
  `f_social_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方账号id',
  `f_social_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方账号',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '租户id',
  PRIMARY KEY (`f_id`, `f_tenant_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '第三方绑定用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_socials_users
-- ----------------------------

-- ----------------------------
-- Table structure for base_sso_app
-- ----------------------------
DROP TABLE IF EXISTS `base_sso_app`;
CREATE TABLE `base_sso_app`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_full_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用名称',
  `f_icon` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用LOGO',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'APP ID',
  `f_app_secret` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'APP SECRET',
  `f_identifier` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '认证地址',
  `f_redirect_uris` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '登录回调URL',
  `f_logout_redirect_uris` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '登出回调URL',
  `f_init_login_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发起登录URL',
  `f_status` int NULL DEFAULT NULL COMMENT '审批状态(0-待审核，1-已通过，2-已拒绝，3-已取消)',
  `f_source_type` int NULL DEFAULT NULL COMMENT '申请来源(0-内部，1-开放平台)',
  `f_default_protocol` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '默认协议',
  `f_user_syn_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户同步URL',
  `f_user_auth_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户验证URL',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序码',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用描述',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_sso_app
-- ----------------------------
INSERT INTO `base_sso_app` VALUES ('768085549729714693', '智能oa工作台', '/api/file/Image/annexpic/6979a9f6224526b39a4ac67a.png', '768085549729714693', '8999753b453f430c8851b658c4ca507f', '', 'http://127.0.0.1:30000/api/oauth/Login/auth2,http://127.0.0.1:30000/api/oauth/Login/socials', 'http://127.0.0.1:30000/api/oauth/Logout/auth2', NULL, 1, 0, 'oidc', 'http://127.0.0.1:30000/api/permission/sso/userList', 'http://127.0.0.1:30000/api/permission/sso/authUser', NULL, '低代码开发平台', 1, '2025-12-09 14:37:47', '349057407209541', '2026-01-16 15:33:40', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_sso_app` VALUES ('784331189832911429', '统一管理平台', '/api/file/Image/annexpic/6979a9ee224526b39a4ac679.png', '784331189832911429', '8b10d46a906d407dac663f4b1f8a1883', NULL, 'http://127.0.0.1:33000/api/oauth/Login/auth2?appKey=manage', 'http://127.0.0.1:33000/api/oauth/Logout/auth2?appKey=manage', NULL, 1, 0, 'oauth2', 'http://127.0.0.1:33000/api/permission/sso/userList', 'http://127.0.0.1:33000/api/permission/sso/authUser', NULL, '统一管理平台', 1, '2026-01-23 10:32:10', '349057407209541', '2026-01-23 14:46:15', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_sso_app` VALUES ('784331251619203653', '统一开放平台', '/api/file/Image/annexpic/6979a9e3224526b39a4ac678.png', '784331251619203653', '9aa56bb5a8244f91967d6f655d226ff2', NULL, 'http://127.0.0.1:33000/api/oauth/Login/auth2?appKey=open', 'http://127.0.0.1:33000/api/oauth/Logout/auth2?appKey=open', 'http://127.0.0.1:33000/api/authz/784331251619203653', 1, 0, 'oauth2', 'http://127.0.0.1:33000/api/permission/sso/userList', 'http://127.0.0.1:33000/api/permission/sso/authUser', NULL, '统一开放平台', 1, '2026-01-23 10:32:25', '349057407209541', '2026-01-23 14:45:57', '349057407209541', NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_sso_record
-- ----------------------------
DROP TABLE IF EXISTS `base_sso_record`;
CREATE TABLE `base_sso_record`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_type` int NULL DEFAULT NULL COMMENT '审核类型(0-应用，1-资源)',
  `f_object_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '数据id',
  `f_status_type` int NULL DEFAULT NULL COMMENT '意见类型(0-待审核，1-已通过，2-已拒绝，3-已取消)',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序码',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_handle_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '处理人员(申请人员)',
  `f_handle_time` datetime NULL DEFAULT NULL COMMENT '处理时间(申请时间)',
  `f_handle_opinion` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '处理意见(申请原因)',
  `f_files` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '文件列表',
  `f_form_data` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '表单记录',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '审批记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_sso_record
-- ----------------------------

-- ----------------------------
-- Table structure for base_sso_resource
-- ----------------------------
DROP TABLE IF EXISTS `base_sso_resource`;
CREATE TABLE `base_sso_resource`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_en_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '资源编码',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '资源描述',
  `f_res_level` int NULL DEFAULT NULL COMMENT '资源等级(0-公开，1-一般，2-敏感)',
  `f_auth_tip` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '授权提示语',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '资源管理' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_sso_resource
-- ----------------------------
INSERT INTO `base_sso_resource` VALUES ('785891809464163141', 'profile', '获取账号昵称、头像等基础信息', 0, '获取账号昵称、头像等基础信息', NULL, NULL, '2026-01-12 17:17:22', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_sso_resource` VALUES ('785891809464163142', 'userid', '获取平台账号编码', 0, '获取账号 id 数据', NULL, NULL, '2026-01-12 17:37:42', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_sso_resource` VALUES ('785891809464163143', 'phone', '获取用户手机号码', 0, '获取用户手机号码', NULL, NULL, '2026-01-12 17:18:05', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_sso_resource` VALUES ('785891809464163144', 'email', '获取用户邮箱', 0, '获取用户邮箱', NULL, NULL, '2026-01-27 15:47:21', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_sso_resource` VALUES ('785891809464163145', 'openid', '用户openid', 0, '', '2025-12-15 14:04:56', '349057407209541', '2026-01-27 15:47:39', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_sso_resource` VALUES ('785891809464163146', 'unionid', '获取平台用户唯一id', 0, '', '2026-01-09 17:58:15', '349057407209541', '2026-01-12 17:37:58', '349057407209541', NULL, NULL, NULL, '0');
INSERT INTO `base_sso_resource` VALUES ('785891809464163147', 'read', '读取用户信息权限', 0, '读取用户信息权限', '2025-12-17 11:22:06', '349057407209541', '2026-01-12 17:39:05', '349057407209541', NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_sys_config
-- ----------------------------
DROP TABLE IF EXISTS `base_sys_config`;
CREATE TABLE `base_sys_config`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '自然主键',
  `f_full_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `f_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '键',
  `f_value` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '值',
  `f_category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统配置' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_sys_config
-- ----------------------------
INSERT INTO `base_sys_config` VALUES ('785468452847485381', NULL, 'mandatoryModificationOfInitialPassword', '0', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485382', NULL, 'lastLoginTimeSwitch', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485383', NULL, 'passwordLengthMinNumber', '6', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485384', NULL, 'isLog', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485385', NULL, 'pageSize', '30', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485386', NULL, 'containsNumbers', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485387', NULL, 'orgLevel', '9', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485388', NULL, 'lockType', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485389', NULL, 'passwordStrengthLimit', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485390', NULL, 'delegateScope', '1', 'SysConfig', NULL, '2026-01-26 13:51:14', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485391', NULL, 'duration', '60', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485392', NULL, 'orgNotCheck', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485393', NULL, 'sysPositionName', '默认岗位', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485394', NULL, 'passwordLogin', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485395', NULL, 'updateCycle', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485396', NULL, 'lockTime', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485397', NULL, 'passwordIsUpdatedRegularly', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485398', NULL, 'passwordLengthMin', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485399', NULL, 'disableOldPassword', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485400', NULL, 'smsLogin', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485401', NULL, 'isForgotPassword', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485402', NULL, 'includeUppercaseLetters', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485403', NULL, 'positionLevel', '9', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485404', NULL, 'flowTodo', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485405', NULL, 'newUserDefaultPassword', '0000', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485406', NULL, 'proxyScope', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485407', NULL, 'emailLogin', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485408', NULL, 'updateInAdvance', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485409', NULL, 'enableVerificationCode', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485410', NULL, 'tokenTimeout', '900', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485411', NULL, 'whiteListIp', '192.168.0.1,192.168.0.2,192.168.0.3,192.168.0.4,192.168.0.5,192.168.0.6,192.168.20.116,192.168.20.128,192.168.20.119', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485412', NULL, 'whitelistSwitch', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485413', NULL, 'passwordErrorsNumber', '5', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485414', NULL, 'verificationCodeNumber', '3', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485415', NULL, 'addSignLevel', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485416', NULL, 'lastLoginTime', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485417', NULL, 'defaultView', 'dayGridMonth', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485418', NULL, 'includeLowercaseLetters', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485419', NULL, 'firstDay', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485420', NULL, 'disableTheNumberOfOldPasswords', '3', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485421', NULL, 'containsCharacters', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485422', NULL, 'singleLogin', '2', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485423', NULL, 'showLunarCalendar', 'false', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485424', NULL, 'delegateAck', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485425', NULL, 'standingSwitch', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485426', NULL, 'sysTheme', '1', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485427', NULL, 'flowSign', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');
INSERT INTO `base_sys_config` VALUES ('785468452847485428', NULL, 'proxyAck', '0', 'SysConfig', NULL, '2026-01-26 13:51:15', '780333457497653573', NULL, NULL, NULL, NULL, NULL, '0');

-- ----------------------------
-- Table structure for base_sys_log
-- ----------------------------
DROP TABLE IF EXISTS `base_sys_log`;
CREATE TABLE `base_sys_log`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户主键',
  `f_user_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户主键',
  `f_type` int NULL DEFAULT NULL COMMENT '日志类型',
  `f_level` int NULL DEFAULT NULL COMMENT '日志级别',
  `f_ip_address` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'IP地址',
  `f_ip_address_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'IP所在城市',
  `f_request_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求地址',
  `f_request_method` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求方法',
  `f_request_duration` int NULL DEFAULT NULL COMMENT '请求耗时',
  `f_json` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '日志内容',
  `f_plat_form` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '平台设备',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_module_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '功能主键',
  `f_module_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '功能名称',
  `f_object_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象Id',
  `f_description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述或说明',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '浏览器',
  `f_request_param` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求参数',
  `f_request_target` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求方法',
  `f_login_mark` int NULL DEFAULT NULL COMMENT '是否登录成功标志',
  `f_login_type` int NULL DEFAULT NULL COMMENT '登录类型',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  `f_app_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用id',
  PRIMARY KEY (`f_id`) USING BTREE,
  INDEX `i_bsl_ft_frm_fru_fct`(`f_type` ASC, `f_request_method` ASC, `f_request_url` ASC, `f_creator_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统日志' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_sys_log
-- ----------------------------

-- ----------------------------
-- Table structure for base_user
-- ----------------------------
DROP TABLE IF EXISTS `base_user`;
CREATE TABLE `base_user`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `f_full_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `f_account` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户',
  `f_mobile` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  `f_email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '电子邮箱',
  `f_head_icon` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '头像',
  `f_enabled_mark` int NULL DEFAULT NULL COMMENT '有效标志(0-禁用，1-启用)',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  `f_is_administrator` int NULL DEFAULT NULL COMMENT '是否管理员',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `f_secretkey` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '秘钥',
  `f_first_log_time` datetime NULL DEFAULT NULL COMMENT '首次登录时间',
  `f_first_log_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '首次登录IP',
  `f_prev_log_time` datetime NULL DEFAULT NULL COMMENT '前次登录时间',
  `f_prev_log_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '前次登录IP',
  `f_last_log_time` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `f_last_log_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最后登录IP',
  `f_log_success_count` int NULL DEFAULT NULL COMMENT '登录成功次数',
  `f_log_error_count` int NULL DEFAULT NULL COMMENT '登录错误次数',
  `f_change_password_date` datetime NULL DEFAULT NULL COMMENT '最后修改密码时间',
  `f_lock_mark` int NULL DEFAULT NULL COMMENT '是否锁定',
  `f_unlock_time` datetime NULL DEFAULT NULL COMMENT '解锁时间',
  `f_preference_json` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '主题外观',
  `f_description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_user
-- ----------------------------
INSERT INTO `base_user` VALUES ('349057407209541', '管理员', 'admin', '15650002365', '5555556@163.com', '207.jpg', 1, NULL, NULL, '2026-01-27 15:30:28', '349057407209541', NULL, NULL, NULL, '0', 1, NULL, '045cbd671a8d67d2110a0b6098025551', '26916bdf390242c9b0ac7ec1442a329e', '2025-08-20 14:59:16', '127.0.0.1', '2026-01-27 17:44:19', '127.0.0.1', '2026-01-27 17:44:19', '127.0.0.1', 1512, 0, '2025-09-30 14:21:51', NULL, NULL, '{\"app\":{\"colorGrayMode\":false,\"colorWeakMode\":false},\"theme\":{\"bgType\":\"\",\"builtinType\":\"default\",\"colorPrimary\":\"hsl(209 100% 55%)\",\"mode\":\"light\",\"semiDarkHeader\":false,\"semiDarkSidebar\":false},\"transition\":{\"enable\":true,\"loading\":true,\"name\":\"fade-slide\",\"progress\":true},\"tabbar\":{\"draggable\":true,\"enable\":true,\"keepAlive\":false,\"maxCount\":0,\"middleClickToClose\":false,\"showIcon\":true,\"styleType\":\"chrome\",\"wheelable\":true},\"widget\":{\"fullscreen\":true,\"globalSearch\":true,\"languageToggle\":true,\"lockScreen\":true,\"notification\":true,\"refresh\":true,\"sidebarToggle\":true}}', NULL);

-- ----------------------------
-- Table structure for base_user_old_password
-- ----------------------------
DROP TABLE IF EXISTS `base_user_old_password`;
CREATE TABLE `base_user_old_password`  (
  `f_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '自然主键',
  `f_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'userid',
  `f_account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户',
  `f_old_password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '旧密码',
  `f_secretkey` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '秘钥',
  `f_sort_code` bigint NULL DEFAULT NULL COMMENT '排序',
  `f_creator_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `f_creator_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `f_last_modify_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `f_last_modify_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `f_delete_time` datetime NULL DEFAULT NULL COMMENT '删除时间',
  `f_delete_user_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除用户',
  `f_delete_mark` int NULL DEFAULT NULL COMMENT '删除标志',
  `f_tenant_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '租户主键',
  PRIMARY KEY (`f_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户旧密码记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_user_old_password
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
