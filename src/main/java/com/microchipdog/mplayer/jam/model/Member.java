package com.microchipdog.mplayer.jam.model;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.microchipdog.mplayer.user.model.User;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Member {
    @Id
    @GeneratedValue
    private int id;
    
    @ManyToOne
    private User user;
    
    private String nickname;
    
    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<Permission> permissions = new HashSet<>();
    
    private Date joinedAt;

    protected Member() {
        
    }

    public Member(User user, String nickname, Set<Permission> permissions) {
        this.user = user;
        this.nickname = nickname;
        this.permissions = new HashSet<>(permissions);
        this.joinedAt = new Date();
    }

    public User getUser() {
        return user;
    }

    public int getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Set<Permission> getPermissions() {
        return permissions;
    }

    public void addPermission(Permission permission) {
        this.permissions.add(permission);
    }

    public void setPermissions(Set<Permission> permissions) {
        this.permissions = new HashSet<>(permissions);
    }

    public Date getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(Date joinedAt) {
        this.joinedAt = joinedAt;
    }
}
