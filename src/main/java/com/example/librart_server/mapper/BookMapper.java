package com.example.librart_server.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.librart_server.entity.Book;

@Mapper
public interface BookMapper extends BaseMapper<Book> {

}
