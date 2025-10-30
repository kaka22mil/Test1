package com.example.demo.controller;
import com.example.demo.entity.Announcement;
import com.example.demo.service.AnnouncementService;
import com.example.demo.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/announcements")
public class AnnouncementController {
    private final AnnouncementService announcementService;

    @Autowired
    public AnnouncementController(AnnouncementService announcementService) {
        this.announcementService = announcementService;
    }

    @GetMapping
    public Result list(@RequestParam(required = false) String title,
                       @RequestParam(required = false) Integer status) {
        List<Announcement> announcements = announcementService.findAll(title, status);
        return Result.success(announcements);
    }

    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        Announcement announcement = announcementService.findById(id);
        return Result.success(announcement);
    }

    @PostMapping
    public Result create(@RequestBody Announcement announcement,
                         @RequestAttribute Integer userId) {
        announcementService.save(announcement, userId);
        return Result.success(announcement.getId() == null ? "公告创建成功" : "公告更新成功");
    }

    @PostMapping("/{id}/publish")
    public Result publish(@PathVariable Integer id) {
        announcementService.publish(id);
        return Result.success("公告发布成功");
    }

    @PostMapping("/{id}/top")
    public Result setTop(@PathVariable Integer id, @RequestParam Boolean isTop) {
        announcementService.setTop(id, isTop);
        return Result.success(isTop ? "公告已置顶" : "公告已取消置顶");
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        announcementService.delete(id);
        return Result.success("公告删除成功");
    }
}