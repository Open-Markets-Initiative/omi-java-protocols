package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.agrona.DirectBuffer;

/**
 * The Odd Lot Ask Long Form Attachment entries of a message, read where they lie.
 *
 * <p>One entry flyweight is rewrapped for each entry, and the list is its own iterator, so reading the entries
 * allocates nothing. An entry returned is valid until the list returns another, and only while the bytes are
 * unchanged; the list itself is valid as long as the message that returned it.</p>
 */
public final class OddLotAskLongFormAttachmentList implements Iterable<OddLotAskLongFormAttachmentEntry>, Iterator<OddLotAskLongFormAttachmentEntry> {

    private final OddLotAskLongFormAttachmentEntry entry = new OddLotAskLongFormAttachmentEntry();

    private DirectBuffer buffer;

    private int offset;

    private int count;

    private int next;

    /**
     * Creates a list wrapping nothing; its message wraps it.
     */
    public OddLotAskLongFormAttachmentList() {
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
    public OddLotAskLongFormAttachmentList wrap(DirectBuffer buffer, int offset, int count) {
        return point(buffer, offset, count, OddLotAskLongFormAttachmentEntry.BYTE_LENGTH);
    }

    private OddLotAskLongFormAttachmentList point(DirectBuffer buffer, int offset, int count, int stride) {
        Objects.requireNonNull(buffer, "buffer");
        if (offset < 0 || count < 0 || stride < OddLotAskLongFormAttachmentEntry.BYTE_LENGTH || offset + (long) count * stride > buffer.capacity()) {
            throw new IndexOutOfBoundsException(count + " entries of " + stride + " bytes at " + offset + " do not lie inside " + buffer.capacity() + " bytes");
        }
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
        this.offset = offset;
        this.count = count;
        entry.attach(buffer);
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
    public OddLotAskLongFormAttachmentEntry get(int index) {
        Objects.checkIndex(index, count);
        int start = offset + index * OddLotAskLongFormAttachmentEntry.BYTE_LENGTH;
        entry.wrap(buffer, start, start + OddLotAskLongFormAttachmentEntry.BYTE_LENGTH);
        return entry;
    }

    /**
     * Starts walking the entries from the first, returning the list itself rather than allocating an iterator.
     *
     * @return this list
     */
    @Override
    public Iterator<OddLotAskLongFormAttachmentEntry> iterator() {
        next = 0;
        return this;
    }

    @Override
    public boolean hasNext() {
        return next < count;
    }

    @Override
    public OddLotAskLongFormAttachmentEntry next() {
        if (next >= count) {
            throw new NoSuchElementException();
        }
        entry.step(offset + next++ * OddLotAskLongFormAttachmentEntry.BYTE_LENGTH);
        return entry;
    }
}
