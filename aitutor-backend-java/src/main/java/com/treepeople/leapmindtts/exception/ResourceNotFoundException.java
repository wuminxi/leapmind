package com.treepeople.leapmindtts.exception;

/**
 * 资源不存在异常
 * <p>
 * 当请求的资源（如复习提醒、事件、课程等）在数据库中不存在时抛出。
 * 全局异常处理器将其映射为 HTTP 404。
 *
 * @author wuminxi
 * @date 2026-07-25
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
