package com.quickbite.onlineorder.model;


import com.quickbite.onlineorder.entity.RestaurantEntity;
import com.quickbite.onlineorder.model.MenuItemDto;


import java.util.List;


public record RestaurantDto(
        Long id,
        String name,
        String address,
        String phone,
        String imageUrl,
        List<MenuItemDto> menuItems
) {


    public RestaurantDto(RestaurantEntity entity, List<MenuItemDto> menuItems) {
        this(entity.id(), entity.name(), entity.address(), entity.phone(), entity.imageUrl(), menuItems);
    }
}
