ALTER table users
    ADD COLUMN gender TINYINT NOT NULL DEFAULT 0 COMMENT '性别',
    ADD COLUMN profession VARCHAR(100) NULL COMMENT '职业',
    ADD COLUMN remark VARCHAR(500) NULL COMMENT '备注',
    ADD COLUMN avatar VARCHAR(255) NULL DEFAULT 'https://www.zlyhub.com/images/blog.png' COMMENT '用户头像URL';