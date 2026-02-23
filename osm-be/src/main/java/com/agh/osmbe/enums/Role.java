package com.agh.osmbe.enums;

//TODO : 나중에 ADMIN, MANAGER의 권한을 어떻게 할지 한번더 고민
public enum Role { // 관리 권한
    ADMIN, // 상위 관리자 ( 비품관리 + 비품 카테고리등 수정가능)
    USER, // 일반 유저
    MANAGER // 승인만 ( 비품관리 X )
}
