package fr.simplon.domedespuys.service.interfaces.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IPageable<T> {
    Page<T> getPages(Pageable pageable);
}
