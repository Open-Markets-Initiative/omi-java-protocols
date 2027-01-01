package omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.agrona.DirectBuffer;

/**
 * The Security Status Workup Group entries of a message, read where they lie.
 *
 * <p>One entry flyweight is rewrapped for each entry, and the list is its own iterator, so reading the entries
 * allocates nothing. An entry returned is valid until the list returns another, and only while the bytes are
 * unchanged; the list itself is valid as long as the message that returned it.</p>
 */
public final class SecurityStatusWorkupGroupList implements Iterable<SecurityStatusWorkupGroupEntry>, Iterator<SecurityStatusWorkupGroupEntry> {

    private final SecurityStatusWorkupGroupEntry entry = new SecurityStatusWorkupGroupEntry();

    private DirectBuffer buffer;

    private int offset;

    private int count;

    private int next;

    private int stride;

    /**
     * Creates a list wrapping nothing; its message wraps it.
     */
    public SecurityStatusWorkupGroupList() {
    }

    /**
     * Points the list at entries, which its message has checked lie inside the bytes it was given.
     *
     * @param buffer the bytes holding the entries
     * @param offset where the first entry starts
     * @param count how many entries there are
     * @return this list
     * @throws IndexOutOfBoundsException when the entries do not lie inside the bytes
     */
    public SecurityStatusWorkupGroupList wrap(DirectBuffer buffer, int offset, int count) {
        return wrap(buffer, offset, count, SecurityStatusWorkupGroupEntry.BYTE_LENGTH);
    }

    /**
     * Points the list at entries as wide as the wire states, which its message has checked lie inside the bytes it
     * was given; what an entry holds past the fields this library reads, a sender's newer fields, is stepped over.
     *
     * @param buffer the bytes holding the entries
     * @param offset where the first entry starts
     * @param count how many entries there are
     * @param stride how wide each entry is, no fewer than {@link SecurityStatusWorkupGroupEntry#BYTE_LENGTH} bytes
     * @return this list
     * @throws IndexOutOfBoundsException when the entries do not lie inside the bytes, or are narrower than {@link SecurityStatusWorkupGroupEntry#BYTE_LENGTH}
     */
    public SecurityStatusWorkupGroupList wrap(DirectBuffer buffer, int offset, int count, int stride) {
        return point(buffer, offset, count, stride);
    }

    private SecurityStatusWorkupGroupList point(DirectBuffer buffer, int offset, int count, int stride) {
        Objects.requireNonNull(buffer, "buffer");
        if (offset < 0 || count < 0 || stride < SecurityStatusWorkupGroupEntry.BYTE_LENGTH || offset + (long) count * stride > buffer.capacity()) {
            throw new IndexOutOfBoundsException(count + " entries of " + stride + " bytes at " + offset + " do not lie inside " + buffer.capacity() + " bytes");
        }
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
        this.offset = offset;
        this.count = count;
        entry.attach(buffer);
        this.stride = stride;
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
    public SecurityStatusWorkupGroupEntry get(int index) {
        Objects.checkIndex(index, count);
        int start = offset + index * stride;
        entry.wrap(buffer, start, start + SecurityStatusWorkupGroupEntry.BYTE_LENGTH);
        return entry;
    }

    /**
     * Starts walking the entries from the first, returning the list itself rather than allocating an iterator.
     *
     * @return this list
     */
    @Override
    public Iterator<SecurityStatusWorkupGroupEntry> iterator() {
        next = 0;
        return this;
    }

    @Override
    public boolean hasNext() {
        return next < count;
    }

    @Override
    public SecurityStatusWorkupGroupEntry next() {
        if (next >= count) {
            throw new NoSuchElementException();
        }
        entry.step(offset + next++ * stride);
        return entry;
    }
}
