package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import org.agrona.DirectBuffer;

/**
 * The New Strategy Instrument Leg Definition Repeating Block entries of a message, read where they lie.
 *
 * <p>One entry flyweight is rewrapped for each entry, and the list is its own iterator, so reading the entries
 * allocates nothing. An entry returned is valid until the list returns another, and only while the bytes are
 * unchanged; the list itself is valid as long as the message that returned it.</p>
 */
public final class NewStrategyInstrumentLegDefinitionRepeatingBlockList implements Iterable<NewStrategyInstrumentLegDefinitionRepeatingBlockEntry>, Iterator<NewStrategyInstrumentLegDefinitionRepeatingBlockEntry> {

    private final NewStrategyInstrumentLegDefinitionRepeatingBlockEntry entry = new NewStrategyInstrumentLegDefinitionRepeatingBlockEntry();

    private DirectBuffer buffer;

    private int offset;

    private int count;

    private int next;

    /**
     * Creates a list wrapping nothing; its message wraps it.
     */
    public NewStrategyInstrumentLegDefinitionRepeatingBlockList() {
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
    public NewStrategyInstrumentLegDefinitionRepeatingBlockList wrap(DirectBuffer buffer, int offset, int count) {
        return point(buffer, offset, count, NewStrategyInstrumentLegDefinitionRepeatingBlockEntry.BYTE_LENGTH);
    }

    private NewStrategyInstrumentLegDefinitionRepeatingBlockList point(DirectBuffer buffer, int offset, int count, int stride) {
        Objects.requireNonNull(buffer, "buffer");
        if (offset < 0 || count < 0 || stride < NewStrategyInstrumentLegDefinitionRepeatingBlockEntry.BYTE_LENGTH || offset + (long) count * stride > buffer.capacity()) {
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
    public NewStrategyInstrumentLegDefinitionRepeatingBlockEntry get(int index) {
        Objects.checkIndex(index, count);
        int start = offset + index * NewStrategyInstrumentLegDefinitionRepeatingBlockEntry.BYTE_LENGTH;
        entry.wrap(buffer, start, start + NewStrategyInstrumentLegDefinitionRepeatingBlockEntry.BYTE_LENGTH);
        return entry;
    }

    /**
     * Starts walking the entries from the first, returning the list itself rather than allocating an iterator.
     *
     * @return this list
     */
    @Override
    public Iterator<NewStrategyInstrumentLegDefinitionRepeatingBlockEntry> iterator() {
        next = 0;
        return this;
    }

    @Override
    public boolean hasNext() {
        return next < count;
    }

    @Override
    public NewStrategyInstrumentLegDefinitionRepeatingBlockEntry next() {
        if (next >= count) {
            throw new NoSuchElementException();
        }
        entry.step(offset + next++ * NewStrategyInstrumentLegDefinitionRepeatingBlockEntry.BYTE_LENGTH);
        return entry;
    }
}
