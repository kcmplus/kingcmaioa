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
package com.kingcmaioa.scheduletask.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * xxl-job log, used to track trigger process
 * @author xuxueli  2015-12-19 23:19:09
 */
@Data
@TableName("xxl_job_log")
public class XxlJobLog {

	@TableId(type = IdType.ASSIGN_ID)
	private String id;
	
	// job info
	@TableField("JOB_GROUP")
	private String jobGroup;
	@TableField("JOB_ID")
	private String jobId;

	// execute info
	@TableField("EXECUTOR_ADDRESS")
	private String executorAddress;
	@TableField("EXECUTOR_HANDLER")
	private String executorHandler;
	@TableField("EXECUTOR_PARAM")
	private String executorParam;
	@TableField("EXECUTOR_SHARDING_PARAM")
	private String executorShardingParam;
	@TableField("EXECUTOR_FAIL_RETRY_COUNT")
	private int executorFailRetryCount;
	
	// trigger info
	@TableField("TRIGGER_TIME")
	private Date triggerTime;
	@TableField("TRIGGER_CODE")
	private int triggerCode;
	@TableField("TRIGGER_MSG")
	private String triggerMsg;
	
	// handle info
	@TableField("HANDLE_TIME")
	private Date handleTime;
	@TableField("HANDLE_CODE")
	private int handleCode;
	@TableField("HANDLE_MSG")
	private String handleMsg;

	// alarm info
	@TableField("ALARM_STATUS")
	private int alarmStatus;

}
