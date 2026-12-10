package me.minebuilders.xcordapi;

/**
 * Simple functional adapter retained from the legacy XCord API.
 *
 * @param <T> adapted value type
 */
public interface Adapter<T>
{

    void adapt(T value);
}
