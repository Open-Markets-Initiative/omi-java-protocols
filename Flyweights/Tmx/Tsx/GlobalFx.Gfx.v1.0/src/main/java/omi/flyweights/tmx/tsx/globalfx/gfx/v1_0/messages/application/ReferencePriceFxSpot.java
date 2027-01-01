package omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.messages.application;

import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.groups.SizeTierEntry;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.groups.SizeTierList;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.types.Codec;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.types.Flyweight;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.types.Message;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.types.TextView;

/**
 * Represents the ReferencePriceFxSpot message from the GlobalFx protocol.
 *
 * <p>
 * Reports a bid and offer reference price at each pre-configured size tier for a currency pair
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferencePriceFxSpot extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reference Price Fx Spot";

    /**
     * The least length of the message in bytes, with no Size Tier entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 31;

    /**
     * Where {@link #currency1()} starts, from the message's start.
     */
    public static final int CURRENCY_1_OFFSET = 1;

    /**
     * Where {@link #currency2()} starts, from the message's start.
     */
    public static final int CURRENCY_2_OFFSET = 4;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 7;

    /**
     * Where {@link #streamId()} starts, from the message's start.
     */
    public static final int STREAM_ID_OFFSET = 15;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 23;

    /**
     * Where {@link #validForSeconds()} starts, from the message's start.
     */
    public static final int VALID_FOR_SECONDS_OFFSET = 27;

    /**
     * Where {@link #numberOfTiers()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TIERS_OFFSET = 30;

    /**
     * Where {@link #sizeTier()} starts, from the message's start.
     */
    public static final int SIZE_TIER_OFFSET = 31;

    private final TextView currency1View = new TextView(3, (byte) ' ', false, true);

    private final TextView currency2View = new TextView(3, (byte) ' ', false, true);

    private final SizeTierList sizeTierList = new SizeTierList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferencePriceFxSpot() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Size Tier entries as {@link #numberOfTiers()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SIZE_TIER_OFFSET + (long) numberOfTiers() * SizeTierEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Base currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency1() {
        return currency1View.wrap(buffer, offset + CURRENCY_1_OFFSET);
    }

    /**
     * Base currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currency1Raw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_1_OFFSET);
    }

    /**
     * Counter currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency2() {
        return currency2View.wrap(buffer, offset + CURRENCY_2_OFFSET);
    }

    /**
     * Counter currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currency2Raw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_2_OFFSET);
    }

    /**
     * Time in microseconds since Jan 1, 1970
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Stream Id, which changes when the sequence number resets
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long streamId() {
        return Codec.getLongBE(buffer, offset + STREAM_ID_OFFSET);
    }

    /**
     * Sequence Number within this Stream Id
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time to live for the prices in this datagram, zero if periodic refresh is not enabled
     *
     * @return the value
     */
    public int validForSeconds() {
        return Codec.getShortBE(buffer, offset + VALID_FOR_SECONDS_OFFSET) & 0xFFFF;
    }

    /**
     * Number of repeating groups following
     *
     * @return the value
     */
    public short numberOfTiers() {
        return (short) (buffer.getByte(offset + NUMBER_OF_TIERS_OFFSET) & 0xFF);
    }

    /**
     * Bid and offer reference prices at one pre-configured size tier
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfTiers()} counts
     */
    public SizeTierList sizeTier() {
        return sizeTierList.wrap(buffer, offset + SIZE_TIER_OFFSET, (int) numberOfTiers());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("currency1=").append(currency1());
        builder.append(", currency2=").append(currency2());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", streamId=").append(Long.toUnsignedString(streamId()));
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", validForSeconds=").append(validForSeconds());
        builder.append(", numberOfTiers=").append(numberOfTiers());
        builder.append(", sizeTier=[");
        SizeTierList entries = sizeTier();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
