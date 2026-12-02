package com.fast.system.mapper;


import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户与角色关联 mapper
 */
@Mapper
public interface UserRoleMapper {
    /**
     * 插入用户和角色关联
     * @param userId 用户ID
     * @param roleId 角色ID
     * @return
     */
    int insertUserRole(Long userId, Long roleId);

    /**
     * 根据用户ID删除用户和角色关联
      * @param userId 用户ID
     * @return 结果
     */
    int deleteUserRoleByUserId(Long userId);

    /**
     * 根据用户ID批量删除用户和角色关联
     * @param userIds 用户ID数组
     * @return 结果
     */
    int deleteUserRoles(Long[] userIds);

    /**
     * 根据用户ID查询全部角色ID（多角色返回多行）
     * @param userId 用户ID
     * @return 角色ID列表，无角色时返回空列表
     */
    List<Long> selectRoleIdsByUserId(Long userId);
    /**
     * 根据角色ID查询绑定该角色的所有用户ID
     */
    List<Long> selectUserIdsByRoleId(Long roleId);

}
