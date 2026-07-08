package com.app.comments.service;

import java.util.List;

import com.app.comments.*;

public interface CommentService {
    CommentDto addComment(Long userId, Long eventId, NewCommentDto dto);

    CommentDto getCommentById(Long commentId);

    List<CommentDto> getCommentsByEventId(Long eventId, Integer from, Integer size);

    CommentDto updateCommentByAuthor(Long userId, Long commentId, UpdateCommentByAuthorRequest request);

    CommentDto updateCommentByModerator(Long userId, Long commentId, UpdateCommentByModeratorRequest request);

    void deleteCommentByAuthor(Long userId, Long commentId);

    void deleteCommentByModerator(Long userId, Long commentId);
}
