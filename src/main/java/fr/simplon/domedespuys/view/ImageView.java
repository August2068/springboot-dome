package fr.simplon.domedespuys.view;

public class ImageView {
    public interface Id {}
    public interface Path {}
    public interface Extension {}
    public interface IsDefault {}
    public interface Product {}
    public interface Url {}
    public interface imageDetails extends Id, Path, Url, Extension, IsDefault, Product, ProductView.Label, ProductView.Description {}
}
