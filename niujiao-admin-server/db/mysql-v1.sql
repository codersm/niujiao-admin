drop table if exists ops_user;
create table ops_user
(
    user_id              BIGINT(20)   NOT NULL primary key AUTO_INCREMENT COMMENT '用户id',
    user_name            VARCHAR(30)  NOT NULL COMMENT '用户名',
    nick_name            VARCHAR(30)  NULL COMMENT '昵称',
    phone                CHAR(11)     NULL COMMENT '手机号',
    avatar               VARCHAR(100) NOT NULL COMMENT '头像',
    password             VARCHAR(16)  NOT NULL COMMENT '密码',
    salt                 VARCHAR(32)  NOT NULL COMMENT '密码盐',
    is_locked            TINYINT(1)   NOT NULL      DEFAULT 0 COMMENT '是否锁定',
    lock_expiration_time DATETIME     NULL COMMENT '锁定过期时间',
    create_time          DATETIME     NOT NULL      default current_timestamp COMMENT '创建时间',
    update_time          DATETIME     not NULL      default current_timestamp on update current_timestamp comment '更新时间',
    create_user_id       BIGINT(20)   NULL not null default -1 comment '创建人id',
    update_user_id       BIGINT(20)   NULL not null default -1 comment '更新人id',
    is_deleted           tinyint(1)      not null      default 0 comment '是否删除',
    version              INT(11)      not null      default 1 comment '版本号'
) engine = InnoDB
  default charset = utf8mb4 comment = '用户表';