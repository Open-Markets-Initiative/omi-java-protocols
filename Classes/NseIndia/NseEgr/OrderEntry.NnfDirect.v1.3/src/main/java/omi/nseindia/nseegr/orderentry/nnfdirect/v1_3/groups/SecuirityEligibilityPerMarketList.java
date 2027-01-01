package omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.groups;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Field;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.PrintOptions;

/**
 * The entries of the SecuirityEligibilityPerMarket repeating group.
 *
 * <p>An array of a stated size: the list always holds that many entries, and only replacing one changes it.</p>
 */
public final class SecuirityEligibilityPerMarketList extends AbstractList<SecuirityEligibilityPerMarketEntry> {

    private static final String NAME = "SecuirityEligibilityPerMarket";

    private final List<SecuirityEligibilityPerMarketEntry> entries = new ArrayList<>();

    private SecuirityEligibilityPerMarketEntry failedEntry;

    private boolean decoded;

    private final int stated;

    /**
     * Creates a list of default entries.
     *
     * @param stated the number of entries the wire carries
     */
    public SecuirityEligibilityPerMarketList(int stated) {
        this.stated = stated;
        fill();
    }

    private void fill() {
        for (int index = entries.size(); index < stated; index++) {
            entries.add(new SecuirityEligibilityPerMarketEntry());
        }
    }

    @Override
    public SecuirityEligibilityPerMarketEntry get(int index) {
        return entries.get(index);
    }

    @Override
    public int size() {
        return entries.size();
    }

    @Override
    public SecuirityEligibilityPerMarketEntry set(int index, SecuirityEligibilityPerMarketEntry entry) {
        Objects.requireNonNull(entry, "entry");
        return entries.set(index, entry);
    }

    @Override
    public void add(int index, SecuirityEligibilityPerMarketEntry entry) {
        throw new UnsupportedOperationException(NAME + " always holds " + stated + " entries");
    }

    @Override
    public SecuirityEligibilityPerMarketEntry remove(int index) {
        throw new UnsupportedOperationException(NAME + " always holds " + stated + " entries");
    }

    @Override
    public void clear() {
        empty();
        fill();
    }

    private void empty() {
        entries.clear();
        modCount++;
        failedEntry = null;
        decoded = false;
    }

    /**
     * Decodes the entries a count states, replacing any held.
     *
     * @param data   the buffer to decode from
     * @param offset the index of the first entry's first byte
     * @param end    the index just past the last byte these entries may read
     * @param count  the number of entries
     * @return true when every entry decoded; a negative count is refused
     */
    public boolean parse(byte[] data, int offset, int end, long count) {
        empty();
        if (count < 0) {
            return false;
        }
        int cursor = offset;
        for (long index = 0; index < count; index++) {
            SecuirityEligibilityPerMarketEntry entry = new SecuirityEligibilityPerMarketEntry();
            if (!entry.parseFrom(data, cursor, end)) {
                failedEntry = entry;
                return false;
            }
            entries.add(entry);
            cursor += SecuirityEligibilityPerMarketEntry.BYTE_LENGTH;
        }
        decoded = true;
        return true;
    }

    /**
     * Encodes every entry into a buffer.
     *
     * @param data   the buffer to encode into
     * @param offset the index of the first entry's first byte
     * @return the index just past the last entry
     * @throws IndexOutOfBoundsException when the entries do not fit at offset
     */
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        for (SecuirityEligibilityPerMarketEntry entry : entries) {
            cursor = entry.encode(data, cursor);
        }
        for (int index = entries.size(); index < stated; index++) {
            cursor = new SecuirityEligibilityPerMarketEntry().encode(data, cursor);
        }
        return cursor;
    }

    /**
     * Returns the bytes these entries occupy on the wire.
     *
     * @return the width in bytes
     */
    public int byteLength() {
        return Math.max(entries.size(), stated) * SecuirityEligibilityPerMarketEntry.BYTE_LENGTH;
    }

    /**
     * Adds the declared padding of every entry, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of the first entry, relative to the start of the message
     * @return the offset just past the last entry
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        int[] padding = SecuirityEligibilityPerMarketEntry.padding();
        for (int index = 0; index < stated; index++) {
            for (int run = 0; run < padding.length; run += 2) {
                runs.add(cursor + padding[run]).add(padding[run + 1]);
            }
            cursor += SecuirityEligibilityPerMarketEntry.BYTE_LENGTH;
        }
        return cursor;
    }

    /**
     * Returns whether the last parse decoded every entry its count stated.
     *
     * @return true when the last parse succeeded
     */
    public boolean isDecoded() {
        return decoded;
    }

    /**
     * Returns the entry that stopped the last parse.
     *
     * @return the entry that failed, or empty when none did
     */
    public Optional<SecuirityEligibilityPerMarketEntry> failedEntry() {
        return Optional.ofNullable(failedEntry);
    }

    /**
     * Returns whether every entry holds only values the protocol declares.
     *
     * @return true when every entry is recognized
     */
    public boolean isRecognized() {
        for (SecuirityEligibilityPerMarketEntry entry : entries) {
            if (!entry.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns whether every entry is complete and holds only declared values.
     *
     * @return true when every entry is valid
     */
    public boolean isValid() {
        for (SecuirityEligibilityPerMarketEntry entry : entries) {
            if (!entry.isValid()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the fields differing from another list, entry by entry. Entries only one list holds are not compared: their count differs.
     *
     * @param other the list to compare against
     * @return this list's differing fields
     */
    public List<Field> diffFields(SecuirityEligibilityPerMarketList other) {
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < Math.min(entries.size(), other.entries.size()); index++) {
            changed.addAll(entries.get(index).diffFields(other.entries.get(index)));
        }
        return changed;
    }

    /**
     * Appends this list's formatted representation.
     *
     * @param builder the destination
     * @param options the display options
     */
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.compact()) {
            builder.append(NAME).append(" [ ");
            for (int index = 0; index < entries.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                entries.get(index).toFormattedString(builder, options);
            }
            builder.append(" ]");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (SecuirityEligibilityPerMarketEntry entry : entries) {
            entry.toFormattedString(builder, nested);
        }
    }
}
