package edu.tor.jboss.dto;

/**
 * User: tor
 * Date: 17.03.2026
 * Time: 19:13
 */
public class UserVO {

    private Long userId;
    private String userName;
    private String departmentName;
    private String categoryName;

    public UserVO(Long userId, String userName,
                  String departmentName,
                  String categoryName) {
        this.userId = userId;
        this.userName = userName;
        this.departmentName = departmentName;
        this.categoryName = categoryName;
    }
}