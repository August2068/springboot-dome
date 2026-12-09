package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.entity.User;

import java.util.List;

public interface ICollectionFromUser <T>{
    List<T> getCollection(User user);
}
