package com.cenocora.manytomany.Repository;

//import com.cenocora.onetomany.model.Wishlist;
import com.cenocora.manytomany.model.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistRepository extends JpaRepository<Wishlist, Integer> {
}
