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
package com.kingcmaioa.database.sql.util;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-13
 */
public class SqlFrameFastUtil {
    
    /**
     * 增填权限
     */
    public static final String INSERT_AUTHORIZE = "INSERT INTO base_authorize (F_ID, f_item_type, f_item_id, "
            + "f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id %COLUMN_KEY% ) VALUES  (?,"
            + "?,?,?,?,?,?,? %COLUMN_PLACEHOLDER%)";
    
    public static final String INSERT_AUTHORIZE2 = "INSERT INTO base_authorize (F_ID, f_item_type, f_item_id, "
            + "f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id %COLUMN_KEY% ) VALUES  (?,"
            + "?,?,?,?,?,TO_DATE(?,'yyyy-mm-dd hh24:mi:ss'),? %COLUMN_PLACEHOLDER%)";
    
    public static final String AUTHOR_DEL = "DELETE FROM base_authorize WHERE (f_object_id in( '{authorizeIds}') AND "
            + "f_item_type in( 'system','module','button','column','form','resource'))";
    
    public static final String INSERT_ADMINISTRATOR = "INSERT INTO base_organize_administrator (f_id, f_user_id, "
            + "f_organize_id, f_organize_type, f_this_layer_add, f_this_layer_edit, f_this_layer_delete, "
            + "f_sub_layer_add, f_sub_layer_edit, f_sub_layer_delete, f_this_layer_select, f_sub_layer_select, "
            + "f_manager_group, f_creator_time, f_creator_user_id,f_enabled_mark %COLUMN_KEY% ) VALUES  (?,?,?,?,?,?,"
            + "?,?,?,?,?,?,?,?,?,? %COLUMN_PLACEHOLDER%)";
    
    public static final String INSERT_ADMINISTRATOR2 = "INSERT INTO base_organize_administrator (f_id, f_user_id, "
            + "f_organize_id, f_organize_type, f_this_layer_add, f_this_layer_edit, f_this_layer_delete, "
            + "f_sub_layer_add, f_sub_layer_edit, f_sub_layer_delete, f_this_layer_select, f_sub_layer_select, "
            + "f_manager_group, f_creator_time, f_creator_user_id,f_enabled_mark %COLUMN_KEY% ) VALUES  (?,?,?,?,?,?,"
            + "?,?,?,?,?,?,?,TO_TIMESTAMP(?,'yyyy-mm-dd hh24:mi:ss'),?,? %COLUMN_PLACEHOLDER%)";
    
    public static final String ADMINISTRATOR_DEL =
            "DELETE FROM base_organize_administrator WHERE (f_user_id in( " + "'{userId}') )";
    
    private SqlFrameFastUtil() {
    }
    
}
