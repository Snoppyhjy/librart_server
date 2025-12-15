package com.example.librart_server.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

@Data
@TableName("books")
public class Book {
    @TableId(type = IdType.AUTO) // 主键自增
    private Integer id;
    private String title;
    private String author;
    private Integer stock;

    
}
