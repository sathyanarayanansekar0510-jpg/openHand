package com.typebot.repository;

import com.typebot.model.DashboardFolder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DashboardFolderRepository extends JpaRepository<DashboardFolder, String> {
    List<DashboardFolder> findByWorkspaceId(String workspaceId);
    List<DashboardFolder> findByParentFolderId(String parentFolderId);
    List<DashboardFolder> findByWorkspaceIdAndParentFolderIdIsNull(String workspaceId);
    List<DashboardFolder> findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT f FROM DashboardFolder f WHERE f.workspaceId = :workspaceId AND f.name = :name AND (:parentId IS NULL AND f.parentFolderId IS NULL OR f.parentFolderId = :parentId)")
    List<DashboardFolder> findByNameAndParentInWorkspace(@Param("workspaceId") String workspaceId, @Param("name") String name, @Param("parentId") String parentId);
}
