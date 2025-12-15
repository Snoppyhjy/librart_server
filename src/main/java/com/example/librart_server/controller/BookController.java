package com.example.librart_server.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.librart_server.entity.Book;
import com.example.librart_server.mapper.BookMapper;

@RestController
@RequestMapping("/book")
@CrossOrigin
public class BookController {
    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;


    // 查所有
    @GetMapping("/list")
    public List<Book> list() {
        return bookMapper.selectList(null);
    }

    // 新增
    @PostMapping("/add")
    public String add(@RequestBody Book book) { // @RequestBody 接收前端发来的 JSON
        bookMapper.insert(book);
        return "添加成功";
    }

    // 删除
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        bookMapper.deleteById(id);
        return "删除成功";
    }
}

