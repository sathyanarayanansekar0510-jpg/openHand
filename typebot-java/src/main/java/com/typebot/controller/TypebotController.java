package com.typebot.controller;

import com.typebot.dto.TypebotDto;
import com.typebot.service.TypebotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Typebot operations.
 */
@RestController
@RequestMapping("/api/typebots")
@Tag(name = "Typebots", description = "Typebot management operations")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TypebotController {

    private final TypebotService typebotService;

    @Autowired
    public TypebotController(TypebotService typebotService) {
        this.typebotService = typebotService;
    }

    @Operation(summary = "Create a new typebot")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Typebot created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/workspaces/{workspaceId}")
    public ResponseEntity<TypebotDto> createTypebot(
            @Parameter(description = "Workspace ID") @PathVariable String workspaceId,
            @Valid @RequestBody TypebotDto.CreateTypebotRequest request) {
        TypebotDto createdTypebot = typebotService.createTypebot(workspaceId, request);
        return new ResponseEntity<>(createdTypebot, HttpStatus.CREATED);
    }

    @Operation(summary = "Get typebot by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Typebot found"),
        @ApiResponse(responseCode = "404", description = "Typebot not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TypebotDto> getTypebotById(
            @Parameter(description = "Typebot ID") @PathVariable String id) {
        return typebotService.getTypebotById(id)
                .map(typebot -> ResponseEntity.ok(typebot))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get typebot by public ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Typebot found"),
        @ApiResponse(responseCode = "404", description = "Typebot not found")
    })
    @GetMapping("/public/{publicId}")
    public ResponseEntity<TypebotDto> getTypebotByPublicId(
            @Parameter(description = "Public typebot ID") @PathVariable String publicId) {
        return typebotService.getTypebotByPublicId(publicId)
                .map(typebot -> ResponseEntity.ok(typebot))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Update typebot")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Typebot updated successfully"),
        @ApiResponse(responseCode = "404", description = "Typebot not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TypebotDto> updateTypebot(
            @Parameter(description = "Typebot ID") @PathVariable String id,
            @Valid @RequestBody TypebotDto.UpdateTypebotRequest request) {
        try {
            TypebotDto updatedTypebot = typebotService.updateTypebot(id, request);
            return ResponseEntity.ok(updatedTypebot);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete typebot")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Typebot deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Typebot not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTypebot(
            @Parameter(description = "Typebot ID") @PathVariable String id) {
        try {
            typebotService.deleteTypebot(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Get typebots by workspace")
    @ApiResponse(responseCode = "200", description = "Typebots retrieved successfully")
    @GetMapping("/workspaces/{workspaceId}")
    public ResponseEntity<List<TypebotDto>> getTypebotsByWorkspace(
            @Parameter(description = "Workspace ID") @PathVariable String workspaceId) {
        List<TypebotDto> typebots = typebotService.getTypebotsByWorkspace(workspaceId);
        return ResponseEntity.ok(typebots);
    }

    @Operation(summary = "Get typebots by workspace with pagination")
    @ApiResponse(responseCode = "200", description = "Typebots retrieved successfully")
    @GetMapping("/workspaces/{workspaceId}/paginated")
    public ResponseEntity<Page<TypebotDto>> getTypebotsByWorkspacePaginated(
            @Parameter(description = "Workspace ID") @PathVariable String workspaceId,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<TypebotDto> typebots = typebotService.getTypebotsByWorkspace(workspaceId, pageable);
        return ResponseEntity.ok(typebots);
    }

    @Operation(summary = "Search typebots by criteria")
    @ApiResponse(responseCode = "200", description = "Typebots retrieved successfully")
    @GetMapping("/workspaces/{workspaceId}/search")
    public ResponseEntity<Page<TypebotDto>> searchTypebots(
            @Parameter(description = "Workspace ID") @PathVariable String workspaceId,
            @Parameter(description = "Name filter") @RequestParam(required = false) String name,
            @Parameter(description = "Archived filter") @RequestParam(required = false) Boolean isArchived,
            @Parameter(description = "Folder ID filter") @RequestParam(required = false) String folderId,
            @Parameter(description = "Published filter") @RequestParam(required = false) Boolean isPublished,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<TypebotDto> typebots = typebotService.searchTypebots(
                workspaceId, name, isArchived, folderId, isPublished, pageable);
        return ResponseEntity.ok(typebots);
    }

    @Operation(summary = "Get typebots by folder")
    @ApiResponse(responseCode = "200", description = "Typebots retrieved successfully")
    @GetMapping("/folders/{folderId}")
    public ResponseEntity<List<TypebotDto>> getTypebotsByFolder(
            @Parameter(description = "Folder ID") @PathVariable String folderId) {
        List<TypebotDto> typebots = typebotService.getTypebotsByFolder(folderId);
        return ResponseEntity.ok(typebots);
    }

    @Operation(summary = "Get root level typebots")
    @ApiResponse(responseCode = "200", description = "Typebots retrieved successfully")
    @GetMapping("/workspaces/{workspaceId}/root")
    public ResponseEntity<List<TypebotDto>> getRootTypebotsByWorkspace(
            @Parameter(description = "Workspace ID") @PathVariable String workspaceId) {
        List<TypebotDto> typebots = typebotService.getRootTypebotsByWorkspace(workspaceId);
        return ResponseEntity.ok(typebots);
    }

    @Operation(summary = "Publish typebot")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Typebot published successfully"),
        @ApiResponse(responseCode = "404", description = "Typebot not found")
    })
    @PostMapping("/{id}/publish")
    public ResponseEntity<TypebotDto> publishTypebot(
            @Parameter(description = "Typebot ID") @PathVariable String id,
            @RequestBody(required = false) TypebotDto.PublishTypebotRequest request) {
        try {
            if (request == null) {
                request = new TypebotDto.PublishTypebotRequest();
            }
            TypebotDto publishedTypebot = typebotService.publishTypebot(id, request);
            return ResponseEntity.ok(publishedTypebot);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Unpublish typebot")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Typebot unpublished successfully"),
        @ApiResponse(responseCode = "404", description = "Typebot not found")
    })
    @PostMapping("/{id}/unpublish")
    public ResponseEntity<TypebotDto> unpublishTypebot(
            @Parameter(description = "Typebot ID") @PathVariable String id) {
        try {
            TypebotDto unpublishedTypebot = typebotService.unpublishTypebot(id);
            return ResponseEntity.ok(unpublishedTypebot);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Archive typebot")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Typebot archived successfully"),
        @ApiResponse(responseCode = "404", description = "Typebot not found")
    })
    @PostMapping("/{id}/archive")
    public ResponseEntity<TypebotDto> archiveTypebot(
            @Parameter(description = "Typebot ID") @PathVariable String id) {
        try {
            TypebotDto archivedTypebot = typebotService.archiveTypebot(id);
            return ResponseEntity.ok(archivedTypebot);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Restore typebot from archive")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Typebot restored successfully"),
        @ApiResponse(responseCode = "404", description = "Typebot not found")
    })
    @PostMapping("/{id}/restore")
    public ResponseEntity<TypebotDto> restoreTypebot(
            @Parameter(description = "Typebot ID") @PathVariable String id) {
        try {
            TypebotDto restoredTypebot = typebotService.restoreTypebot(id);
            return ResponseEntity.ok(restoredTypebot);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Duplicate typebot")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Typebot duplicated successfully"),
        @ApiResponse(responseCode = "404", description = "Typebot not found")
    })
    @PostMapping("/{id}/duplicate")
    public ResponseEntity<TypebotDto> duplicateTypebot(
            @Parameter(description = "Typebot ID") @PathVariable String id,
            @Parameter(description = "New name for duplicated typebot") @RequestParam(required = false) String newName) {
        try {
            TypebotDto duplicatedTypebot = typebotService.duplicateTypebot(id, newName);
            return new ResponseEntity<>(duplicatedTypebot, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Get typebot statistics")
    @ApiResponse(responseCode = "200", description = "Statistics retrieved successfully")
    @GetMapping("/workspaces/{workspaceId}/statistics")
    public ResponseEntity<TypebotService.TypebotStatistics> getTypebotStatistics(
            @Parameter(description = "Workspace ID") @PathVariable String workspaceId) {
        TypebotService.TypebotStatistics statistics = typebotService.getTypebotStatistics(workspaceId);
        return ResponseEntity.ok(statistics);
    }
}