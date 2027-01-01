package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Iceberg Tip Delay Group.
 *
 * <p>
 * IcebergTipDelayGrp
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IcebergTipDelayGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #icebergTipDelayId()} starts, from the entry's start.
     */
    public static final int ICEBERG_TIP_DELAY_ID_OFFSET = 0;

    /**
     * Where {@link #minReplenishDelay()} starts, from the entry's start.
     */
    public static final int MIN_REPLENISH_DELAY_OFFSET = 10;

    /**
     * Where {@link #maxReplenishDelay()} starts, from the entry's start.
     */
    public static final int MAX_REPLENISH_DELAY_OFFSET = 14;

    private final TextView icebergTipDelayIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IcebergTipDelayGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * IcebergTipDelayID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView icebergTipDelayId() {
        return icebergTipDelayIdView.wrap(buffer, offset + ICEBERG_TIP_DELAY_ID_OFFSET);
    }

    /**
     * MinReplenishDelay
     *
     * @return the value
     */
    public int minReplenishDelay() {
        return Codec.getIntBE(buffer, offset + MIN_REPLENISH_DELAY_OFFSET);
    }

    /**
     * MaxReplenishDelay
     *
     * @return the value
     */
    public int maxReplenishDelay() {
        return Codec.getIntBE(buffer, offset + MAX_REPLENISH_DELAY_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("icebergTipDelayId=").append(icebergTipDelayId());
        builder.append(", minReplenishDelay=").append(minReplenishDelay());
        builder.append(", maxReplenishDelay=").append(maxReplenishDelay());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
