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
package com.kingcmaioa.flowable.controller;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.controller.SuperController;
import com.kingcmaioa.base.entity.SuperEntity;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.CommentEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.model.comment.CommentCrForm;
import com.kingcmaioa.flowable.model.comment.CommentListVO;
import com.kingcmaioa.flowable.model.comment.CommentPagination;
import com.kingcmaioa.flowable.model.task.TaskUserListModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.service.CommentService;
import com.kingcmaioa.flowable.service.TaskService;
import com.kingcmaioa.flowable.service.TemplateNodeService;
import com.kingcmaioa.flowable.util.ServiceUtil;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.XSSEscape;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * 流程评论
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 */
@Tag(name = "流程评论", description = "Comment")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/workflow/comment")
public class CommentController extends SuperController<CommentService, CommentEntity> {
    
    private final ServiceUtil serviceUtil;
    
    private final CommentService commentService;
    
    private final TaskService taskService;
    
    private final TemplateNodeService templateNodeService;
    
    /**
     * 获取流程评论列表
     *
     * @param pagination 分页模型
     */
    @Operation(summary = "获取流程评论列表")
    @GetMapping
    public ActionResult<PageListVO<CommentListVO>> list(CommentPagination pagination) {
        TaskUserListModel taskUserList = taskService.getTaskUserList(pagination.getTaskId());
        List<String> allUserIdList = taskUserList.getAllUserIdList();
        UserInfo userInfo = UserProvider.getUser();
        List<CommentListVO> listVO = new ArrayList<>();
        if (allUserIdList.contains(userInfo.getUserId())) {
            List<CommentEntity> list = commentService.getlist(pagination);
            List<String> replyId = list.stream()
                    .map(CommentEntity::getReplyId)
                    .filter(StringUtil::isNotEmpty)
                    .collect(Collectors.toList());
            List<CommentEntity> replyList = commentService.getlist(replyId);
            for (CommentEntity entity : list) {
                CommentListVO vo = JsonUtil.getJsonToBean(entity, CommentListVO.class);
                listVO.add(vo);
            }
            List<String> userId = list.stream().map(SuperEntity::getCreatorUserId).collect(Collectors.toList());
            userId.addAll(replyList.stream().map(CommentEntity::getCreatorUserId).collect(Collectors.toList()));
            
            List<UserEntity> userName = serviceUtil.getUserName(userId);
            for (CommentListVO commentModel : listVO) {
                UserEntity userEntity = userName.stream()
                        .filter(t -> t.getId().equals(commentModel.getCreatorUserId()))
                        .findFirst()
                        .orElse(null);
                if (commentModel.getCreatorUserId().equals(userInfo.getUserId()) && !"1".equals(
                        String.valueOf(commentModel.getDeleteShow()))) {
                    commentModel.setIsDel(1); //1-删除按钮显示
                } else if ("1".equals(String.valueOf(commentModel.getDeleteShow()))) {
                    commentModel.setIsDel(2); //1-删除按钮显示
                    commentModel.setText("该评论已被删除");
                } else {
                    commentModel.setIsDel(0);
                }
                commentModel.setCreatorUser(
                        userEntity != null ? userEntity.getRealName() + "/" + userEntity.getAccount() : "");
                commentModel.setCreatorUserHeadIcon(
                        userEntity != null ? userEntity.getHeadIcon() : commentModel.getCreatorUserHeadIcon());
                List<CommentEntity> collect = replyList.stream()
                        .filter(t -> t.getId().equals(commentModel.getReplyId()))
                        .collect(Collectors.toList());
                StringJoiner name = new StringJoiner(",");
                StringJoiner text = new StringJoiner(",");
                for (CommentEntity replyEntity : collect) {
                    if (null != replyEntity) {
                        userName.stream()
                                .filter(t -> t.getId().equals(replyEntity.getCreatorUserId()))
                                .findFirst()
                                .ifPresent(user -> name.add(user.getRealName() + "/" + user.getAccount()));
                        String resText = ("1".equals(String.valueOf(replyEntity.getDeleteShow())) || "1".equals(
                                String.valueOf(replyEntity.getDeleteMark()))) ? "该评论已被删除"
                                : replyEntity.getText();
                        text.add(resText);
                    }
                }
                commentModel.setReplyText(text.toString());
                commentModel.setReplyUser(name.toString());
                list.stream()
                        .filter(e -> ObjectUtil.equals(e.getId(), commentModel.getId()))
                        .findFirst()
                        .ifPresent(entity -> commentModel.setFile(entity.getFiles()));
            }
        }
        PaginationVO vo = JsonUtil.getJsonToBean(pagination, PaginationVO.class);
        return ActionResult.page(listVO, vo);
    }
    
    /**
     * 新建流程评论
     *
     * @param commentForm 流程评论模型
     */
    @Operation(summary = "新建流程评论")
    @PostMapping
    @Parameter(name = "commentForm", description = "流程评论模型", required = true)
    public ActionResult<String> create(@RequestBody @Valid CommentCrForm commentForm) throws WorkFlowException {
        CommentEntity entity = JsonUtil.getJsonToBean(commentForm, CommentEntity.class);
        entity.setText(XSSEscape.escapeImgOnlyBase64(entity.getText()));
        entity.setFiles(commentForm.getFile());
        commentService.create(entity);
        return ActionResult.success(MsgCode.SU002.get());
    }
    
    /**
     * 删除流程评论
     *
     * @param id 主键
     */
    @Operation(summary = "删除流程评论")
    @DeleteMapping("/{id}")
    @Parameter(name = "id", description = "主键", required = true)
    public ActionResult<String> delete(@PathVariable("id") String id) {
        CommentEntity entity = commentService.getInfo(id);
        if (entity.getCreatorUserId().equals(UserProvider.getUser().getUserId())) {
            boolean delComment = false;
            TaskEntity task = taskService.getInfoSubmit(entity.getTaskId(), TaskEntity::getId, TaskEntity::getFlowId);
            if (task != null) {
                TemplateNodeEntity nodeEntity = templateNodeService.getList(task.getFlowId())
                        .stream()
                        .filter(e -> Objects.equals(NodeEnum.GLOBAL.getType(), e.getNodeType()))
                        .findFirst()
                        .orElse(null);
                if (nodeEntity != null) {
                    NodeModel nodeModel = JsonUtil.getJsonToBean(nodeEntity.getNodeJson(), NodeModel.class);
                    delComment = nodeModel.getHasCommentDeletedTips();
                }
            }
            commentService.delete(entity, delComment);
            return ActionResult.success(MsgCode.SU003.get());
        }
        return ActionResult.success(MsgCode.FA003.get());
    }
    
}
