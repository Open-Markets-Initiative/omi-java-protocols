package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.MarginTradingFlag;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.MarketPhaseFlag;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Long Order Commercial Fields Group.
 *
 * <p>
 * CommercialFields
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LongOrderCommercialFieldsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #marketPhaseFlag()} starts, from the entry's start.
     */
    public static final int MARKET_PHASE_FLAG_OFFSET = 0;

    /**
     * Where {@link #marginTradingFlag()} starts, from the entry's start.
     */
    public static final int MARGIN_TRADING_FLAG_OFFSET = 1;

    /**
     * Where {@link #accessFlag()} starts, from the entry's start.
     */
    public static final int ACCESS_FLAG_OFFSET = 2;

    /**
     * Where {@link #traderId()} starts, from the entry's start.
     */
    public static final int TRADER_ID_OFFSET = 3;

    /**
     * Where {@link #senderLocationId()} starts, from the entry's start.
     */
    public static final int SENDER_LOCATION_ID_OFFSET = 19;

    /**
     * Where {@link #deskId()} starts, from the entry's start.
     */
    public static final int DESK_ID_OFFSET = 30;

    private final TextView traderIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView senderLocationIdView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView deskIdView = new TextView(11, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LongOrderCommercialFieldsGroupEntry() {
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
     * marketPhaseFlag
     *
     * @return the value, or null when the protocol declares none for {@link #marketPhaseFlagRaw()}
     */
    public MarketPhaseFlag marketPhaseFlag() {
        return MarketPhaseFlag.get(marketPhaseFlagRaw());
    }

    /**
     * marketPhaseFlag
     *
     * @return the value as it was sent
     */
    public short marketPhaseFlagRaw() {
        return (short) (buffer.getByte(offset + MARKET_PHASE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * marginTradingFlag
     *
     * @return the value, or null when the protocol declares none for {@link #marginTradingFlagRaw()}
     */
    public MarginTradingFlag marginTradingFlag() {
        return MarginTradingFlag.get(marginTradingFlagRaw());
    }

    /**
     * marginTradingFlag
     *
     * @return the value as it was sent
     */
    public short marginTradingFlagRaw() {
        return (short) (buffer.getByte(offset + MARGIN_TRADING_FLAG_OFFSET) & 0xFF);
    }

    /**
     * accessFlag
     *
     * @return the value
     */
    public short accessFlag() {
        return (short) (buffer.getByte(offset + ACCESS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * traderID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * senderLocationID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderLocationId() {
        return senderLocationIdView.wrap(buffer, offset + SENDER_LOCATION_ID_OFFSET);
    }

    /**
     * deskID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView deskId() {
        return deskIdView.wrap(buffer, offset + DESK_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MarketPhaseFlag marketPhaseFlag = marketPhaseFlag();
        if (marketPhaseFlag == null) {
            builder.append("marketPhaseFlag=").append(marketPhaseFlagRaw());
        }
        else {
            builder.append("marketPhaseFlag=").append(marketPhaseFlag.name());
        }
        MarginTradingFlag marginTradingFlag = marginTradingFlag();
        if (marginTradingFlag == null) {
            builder.append(", marginTradingFlag=").append(marginTradingFlagRaw());
        }
        else {
            builder.append(", marginTradingFlag=").append(marginTradingFlag.name());
        }
        builder.append(", accessFlag=").append(accessFlag());
        builder.append(", traderId=").append(traderId());
        builder.append(", senderLocationId=").append(senderLocationId());
        builder.append(", deskId=").append(deskId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
