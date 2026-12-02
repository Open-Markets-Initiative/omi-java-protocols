package omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.groups;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.agrona.DirectBuffer;

/**
 * The Delta Price Point entries of a message, read where they lie.
 *
 * <p>One entry flyweight is rewrapped for each entry, and the list is its own iterator, so reading the entries
 * allocates nothing. An entry returned is valid until the list returns another, and only while the bytes are
 * unchanged; the list itself is valid as long as the message that returned it.</p>
 */
public final class DeltaPricePointList implements Iterable<DeltaPricePointEntry>, Iterator<DeltaPricePointEntry> {

    private final DeltaPricePointEntry entry = new DeltaPricePointEntry();

    private DirectBuffer buffer;

    private int offset;

    private int count;

    private int next;

    /**
     * Creates a list wrapping nothing; its message wraps it.
     */
    public DeltaPricePointList() {
    }

    /**
     * Points the list at entries, which its message has checked lie inside the bytes it was given.
     *
     * @param buffer the bytes holding the entries
     * @param offset where the first entry starts
     * @param count how many entries there are
     * @return this list
     */
    public DeltaPricePointList wrap(DirectBuffer buffer, int offset, int count) {
        this.buffer = buffer;
        this.offset = offset;
        this.count = count;
        this.next = 0;
        return this;
    }

    /**
     * Gets how many entries there are.
     *
     * @return the count
     */
    public int count() {
        return count;
    }

    /**
     * Gets one entry, rewrapping the list's one entry flyweight.
     *
     * @param index the entry's position, from zero
     * @return the entry
     * @throws IndexOutOfBoundsException when there is no entry at the index
     */
    public DeltaPricePointEntry get(int index) {
        Objects.checkIndex(index, count);
        int start = offset + index * DeltaPricePointEntry.BYTE_LENGTH;
        entry.wrap(buffer, start, start + DeltaPricePointEntry.BYTE_LENGTH);
        return entry;
    }

    /**
     * Starts walking the entries from the first, returning the list itself rather than allocating an iterator.
     *
     * @return this list
     */
    @Override
    public Iterator<DeltaPricePointEntry> iterator() {
        next = 0;
        return this;
    }

    @Override
    public boolean hasNext() {
        return next < count;
    }

    @Override
    public DeltaPricePointEntry next() {
        if (next >= count) {
            throw new NoSuchElementException();
        }
        return get(next++);
    }
}
