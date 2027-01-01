package omi.flyweights.siac.cts.output.cta.v2_10.groups;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.agrona.DirectBuffer;

/**
 * The Participants entries of a message, read where they lie.
 *
 * <p>One entry flyweight is rewrapped for each entry, and the list is its own iterator, so reading the entries
 * allocates nothing. An entry returned is valid until the list returns another, and only while the bytes are
 * unchanged; the list itself is valid as long as the message that returned it.</p>
 */
public final class ParticipantsList implements Iterable<ParticipantsEntry>, Iterator<ParticipantsEntry> {

    private final ParticipantsEntry entry = new ParticipantsEntry();

    private DirectBuffer buffer;

    private int offset;

    private int count;

    private int next;

    /**
     * Creates a list wrapping nothing; its message wraps it.
     */
    public ParticipantsList() {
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
    public ParticipantsList wrap(DirectBuffer buffer, int offset, int count) {
        return point(buffer, offset, count, ParticipantsEntry.BYTE_LENGTH);
    }

    private ParticipantsList point(DirectBuffer buffer, int offset, int count, int stride) {
        Objects.requireNonNull(buffer, "buffer");
        if (offset < 0 || count < 0 || stride < ParticipantsEntry.BYTE_LENGTH || offset + (long) count * stride > buffer.capacity()) {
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
    public ParticipantsEntry get(int index) {
        Objects.checkIndex(index, count);
        int start = offset + index * ParticipantsEntry.BYTE_LENGTH;
        entry.wrap(buffer, start, start + ParticipantsEntry.BYTE_LENGTH);
        return entry;
    }

    /**
     * Starts walking the entries from the first, returning the list itself rather than allocating an iterator.
     *
     * @return this list
     */
    @Override
    public Iterator<ParticipantsEntry> iterator() {
        next = 0;
        return this;
    }

    @Override
    public boolean hasNext() {
        return next < count;
    }

    @Override
    public ParticipantsEntry next() {
        if (next >= count) {
            throw new NoSuchElementException();
        }
        entry.step(offset + next++ * ParticipantsEntry.BYTE_LENGTH);
        return entry;
    }
}
