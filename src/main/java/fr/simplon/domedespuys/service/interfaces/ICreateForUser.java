package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.entity.User;

public interface ICreateForUser <T, D> {
    T create(D dto, User user);
}
