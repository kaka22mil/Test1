package com.example.demo.mapper;
import com.example.demo.entity.Announcement;
import org.apache.ibatis.annotations.*;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface AnnouncementMapper {
    @Select("SELECT a.*, u.real_name as publisherName FROM announcement a LEFT JOIN user u ON a.publisher_id = u.id WHERE a.id = #{id}")
    Announcement findById(Integer id);

    @Select("<script>" +
            "SELECT a.*, u.real_name as publisherName FROM announcement a LEFT JOIN user u ON a.publisher_id = u.id " +
            "WHERE 1=1 " +
            "<if test='title != null'> AND a.title LIKE CONCAT('%', #{title}, '%') </if>" +
            "<if test='status != null'> AND a.status = #{status} </if>" +
            "ORDER BY a.is_top DESC, a.publish_time DESC" +
            "</script>")
    List<Announcement> findAll(@Param("title") String title, @Param("status") Integer status);

    @Insert("INSERT INTO announcement(title, content, publisher_id, publish_time, status, is_top, create_time, update_time) " +
            "VALUES(#{title}, #{content}, #{publisherId}, #{publishTime}, #{status}, #{isTop}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Announcement announcement);

    @Update("UPDATE announcement SET title=#{title}, content=#{content}, status=#{status}, " +
            "is_top=#{isTop}, update_time=#{updateTime} WHERE id=#{id}")
    void update(Announcement announcement);

    @Update("UPDATE announcement SET status=1, publish_time=#{publishTime} WHERE id=#{id}")
    void publish(@Param("id") Integer id, @Param("publishTime") LocalDateTime publishTime);

    @Update("UPDATE announcement SET is_top=#{isTop} WHERE id=#{id}")
    void setTop(@Param("id") Integer id, @Param("isTop") Integer isTop);

    @Delete("DELETE FROM announcement WHERE id = #{id}")
    void delete(Integer id);
}