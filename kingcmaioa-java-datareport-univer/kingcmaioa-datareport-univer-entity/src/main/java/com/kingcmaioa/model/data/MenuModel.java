/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.model.data;

import lombok.Data;

import java.util.List;

/**
 * 可视化菜单对象
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024/4/6
 */
@Data
public class MenuModel {
	/**
	 * 功能id
	 */
	private String id;

	/**
	 * 功能名
	 */
	private String fullName;

	/**
	 * 功能编码
	 */
	private String enCode;

	private Integer pc;

	private Integer app;

	private List<String> pcModuleParentId;

	private List<String> appModuleParentId;

	private Integer type;

	private String platformRelease;
}
