package omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application;

import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.ImbalanceSide;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.MarketOrderImbalanceSide;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Codec;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Flyweight;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.TextView;

/**
 * Represents the MocImbalanceMessage message from the QuantumFeedLevel2Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MocImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Moc Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #imbalanceSide()} starts, from the message's start.
     */
    public static final int IMBALANCE_SIDE_OFFSET = 12;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 13;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 17;

    /**
     * Where {@link #imbalanceReferencePrice()} starts, from the message's start.
     */
    public static final int IMBALANCE_REFERENCE_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #imbalanceReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #pairedVolume()} starts, from the message's start.
     */
    public static final int PAIRED_VOLUME_OFFSET = 33;

    /**
     * Where {@link #marketOrderImbalanceVolume()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_IMBALANCE_VOLUME_OFFSET = 37;

    /**
     * Where {@link #marketOrderImbalanceSide()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_IMBALANCE_SIDE_OFFSET = 41;

    /**
     * Where {@link #nearIndicativeClosingPrice()} starts, from the message's start.
     */
    public static final int NEAR_INDICATIVE_CLOSING_PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #nearIndicativeClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEAR_INDICATIVE_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #farIndicativeClosingPrice()} starts, from the message's start.
     */
    public static final int FAR_INDICATIVE_CLOSING_PRICE_OFFSET = 50;

    /**
     * The decimal places of {@link #farIndicativeClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FAR_INDICATIVE_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #priceVariation()} starts, from the message's start.
     */
    public static final int PRICE_VARIATION_OFFSET = 58;

    /**
     * The decimal places of {@link #priceVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_VARIATION_DECIMALS = 2;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MocImbalanceMessage() {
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
     * A Unique Alphanumeric Identifier For A Security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Marker To Indicate Which Side Has An Imbalance Volume For Market On Close
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceSideRaw()}
     */
    public ImbalanceSide imbalanceSide() {
        return ImbalanceSide.get(imbalanceSideRaw());
    }

    /**
     * Marker To Indicate Which Side Has An Imbalance Volume For Market On Close
     *
     * @return the value as it was sent
     */
    public char imbalanceSideRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Identifies The Volume Of Shares Of The Imbalance Side For Market On Close
     *
     * @return the value
     */
    public long imbalanceVolume() {
        return Codec.getIntLE(buffer, offset + IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
    }

    /**
     * The Price That Determines If A Given Limit Priced Market On Close Loc Order Can Contribute To The Moc Imbalance All Loc Orders That Are Priced Equal To Or More Aggressively Than This Price Will Contribute To The Moc Imbalance
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_REFERENCE_PRICE_DECIMALS
     */
    public long imbalanceReferencePrice() {
        return Codec.getLongLE(buffer, offset + IMBALANCE_REFERENCE_PRICE_OFFSET);
    }

    /**
     * The Number Of Moc And Loc Shares That Are Able Be Matched At The Reference Price
     *
     * @return the value
     */
    public long pairedVolume() {
        return Codec.getIntLE(buffer, offset + PAIRED_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates The Share Imbalance When Considering Moc Orders Only Note This Will Not Change From Freeze Period As Moc Orders Are Not Allowed After This Time
     *
     * @return the value
     */
    public long marketOrderImbalanceVolume() {
        return Codec.getIntLE(buffer, offset + MARKET_ORDER_IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side Buy Or Sell Of The Market Order Imbalance Volume
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderImbalanceSideRaw()}
     */
    public MarketOrderImbalanceSide marketOrderImbalanceSide() {
        return MarketOrderImbalanceSide.get(marketOrderImbalanceSideRaw());
    }

    /**
     * Side Buy Or Sell Of The Market Order Imbalance Volume
     *
     * @return the value as it was sent
     */
    public char marketOrderImbalanceSideRaw() {
        return (char) (buffer.getByte(offset + MARKET_ORDER_IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * The Calculated Closing Price That Will Maximize The Number Of Shares Matched Based On On Close Orders Moc Loc And Visible Continuous Market Orders Effectively This Is The Price At Which The Closing Print Would Occur At The Time Of Publication
     *
     * @return the raw integer, the value times ten to the power of NEAR_INDICATIVE_CLOSING_PRICE_DECIMALS
     */
    public long nearIndicativeClosingPrice() {
        return Codec.getLongLE(buffer, offset + NEAR_INDICATIVE_CLOSING_PRICE_OFFSET);
    }

    /**
     * The Calculated Closing Price That Will Maximize The Number Of Shares Matched Based On Closing Interest Only Moc Loc This Calculation Excludes Continuous Market Orders
     *
     * @return the raw integer, the value times ten to the power of FAR_INDICATIVE_CLOSING_PRICE_DECIMALS
     */
    public long farIndicativeClosingPrice() {
        return Codec.getLongLE(buffer, offset + FAR_INDICATIVE_CLOSING_PRICE_OFFSET);
    }

    /**
     * This Field Indicates The Absolute Value Of The Percentage Of Deviation Of The Near Indicative Closing Price From The Reference Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_VARIATION_DECIMALS
     */
    public long priceVariation() {
        return Codec.getIntLE(buffer, offset + PRICE_VARIATION_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        ImbalanceSide imbalanceSide = imbalanceSide();
        if (imbalanceSide == null) {
            builder.append(", imbalanceSide=").append(imbalanceSideRaw());
        }
        else {
            builder.append(", imbalanceSide=").append(imbalanceSide.name());
        }
        builder.append(", imbalanceVolume=").append(imbalanceVolume());
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
        builder.append(", imbalanceReferencePrice=").append(Long.toUnsignedString(imbalanceReferencePrice()));
        builder.append(", pairedVolume=").append(pairedVolume());
        builder.append(", marketOrderImbalanceVolume=").append(marketOrderImbalanceVolume());
        MarketOrderImbalanceSide marketOrderImbalanceSide = marketOrderImbalanceSide();
        if (marketOrderImbalanceSide == null) {
            builder.append(", marketOrderImbalanceSide=").append(marketOrderImbalanceSideRaw());
        }
        else {
            builder.append(", marketOrderImbalanceSide=").append(marketOrderImbalanceSide.name());
        }
        builder.append(", nearIndicativeClosingPrice=").append(Long.toUnsignedString(nearIndicativeClosingPrice()));
        builder.append(", farIndicativeClosingPrice=").append(Long.toUnsignedString(farIndicativeClosingPrice()));
        builder.append(", priceVariation=").append(priceVariation());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
