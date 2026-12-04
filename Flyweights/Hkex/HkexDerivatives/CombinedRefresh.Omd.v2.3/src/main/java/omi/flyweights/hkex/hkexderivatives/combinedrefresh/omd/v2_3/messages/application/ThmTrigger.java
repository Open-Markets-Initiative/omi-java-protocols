package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_3.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_3.enums.InstrumentGroup;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_3.enums.Market;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_3.enums.ThmStatus;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_3.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_3.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_3.types.Message;

/**
 * Represents the ThmTrigger message from the CombinedRefresh protocol.
 *
 * <p>
 * Generated when trading halt is triggered on a particular instrument class.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ThmTrigger extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Thm Trigger";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #instrumentClassKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_KEY_OFFSET = 0;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 4;

    /**
     * Where {@link #instrumentGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_OFFSET = 6;

    /**
     * Where {@link #modifier()} starts, from the message's start.
     */
    public static final int MODIFIER_OFFSET = 8;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 9;

    /**
     * Where {@link #thmStatus()} starts, from the message's start.
     */
    public static final int THM_STATUS_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ThmTrigger() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * A short-cut key of the Instrument Class
     *
     * @return the value
     */
    public long instrumentClassKey() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_CLASS_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Code
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * Market Code
     *
     * @return the value as it was sent
     */
    public int marketRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument Group
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentGroupRaw()}
     */
    public InstrumentGroup instrumentGroup() {
        return InstrumentGroup.get(instrumentGroupRaw());
    }

    /**
     * Instrument Group
     *
     * @return the value as it was sent
     */
    public int instrumentGroupRaw() {
        return Codec.getShortLE(buffer, offset + INSTRUMENT_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * Value is incremented by one each time the instrument is involved in an issue, split, etc
     *
     * @return the value
     */
    public short modifier() {
        return (short) (buffer.getByte(offset + MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * Numerical identifier of the Underlying
     *
     * @return the value
     */
    public long commodityCode() {
        return Codec.getIntLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Status of the THM
     *
     * @return the value, or null when the protocol declares none for {@link #thmStatusRaw()}
     */
    public ThmStatus thmStatus() {
        return ThmStatus.get(thmStatusRaw());
    }

    /**
     * Status of the THM
     *
     * @return the value as it was sent
     */
    public short thmStatusRaw() {
        return (short) (buffer.getByte(offset + THM_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentClassKey=").append(instrumentClassKey());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        InstrumentGroup instrumentGroup = instrumentGroup();
        if (instrumentGroup == null) {
            builder.append(", instrumentGroup=").append(instrumentGroupRaw());
        }
        else {
            builder.append(", instrumentGroup=").append(instrumentGroup.name());
        }
        builder.append(", modifier=").append(modifier());
        builder.append(", commodityCode=").append(commodityCode());
        ThmStatus thmStatus = thmStatus();
        if (thmStatus == null) {
            builder.append(", thmStatus=").append(thmStatusRaw());
        }
        else {
            builder.append(", thmStatus=").append(thmStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
