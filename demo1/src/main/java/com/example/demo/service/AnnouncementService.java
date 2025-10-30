package com.example.demo.service;
import com.example.demo.entity.Announcement;
import com.example.demo.mapper.AnnouncementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnnouncementService {
    private final AnnouncementMapper announcementMapper;

    @Autowired
    public AnnouncementService(AnnouncementMapper announcementMapper) {
        this.announcementMapper = announcementMapper;
    }

    public Announcement findById(Integer id) {
        return announcementMapper.findById(id);
    }

    public List<Announcement> findAll(String title, Integer status) {
        return announcementMapper.findAll(title, status);
    }

    public void save(Announcement announcement, Integer publisherId) {
        if (announcement.getId() == null) {
            announcement.setPublisherId(publisherId);
            announcement.setCreateTime(LocalDateTime.now());
            announcement.setUpdateTime(LocalDateTime.now());
            announcementMapper.insert(announcement);
        } else {
            announcement.setUpdateTime(LocalDateTime.now());
            announcementMapper.update(announcement);
        }
    }

    public void publish(Integer id) {
        announcementMapper.publish(id, LocalDateTime.now());
    }

    public void setTop(Integer id, Boolean isTop) {
        announcementMapper.setTop(id, isTop ? 1 : 0);
    }

    public void delete(Integer id) {
        announcementMapper.delete(id);
    }
}
