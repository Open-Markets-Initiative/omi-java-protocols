package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.types.Message;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.types.TextView;

/**
 * Represents the AuctionCollarMessage message from the Output protocol.
 *
 * <p>
 * Auction Collar Message published by primary markets using an automated reopening to communicate auction collars after a LULD Trading Pause
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionCollarMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Collar Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #marketCenterOriginator()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 26;

    /**
     * Where {@link #tradingActionSequenceNumber()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_SEQUENCE_NUMBER_OFFSET = 37;

    /**
     * Where {@link #collarReferencePrice()} starts, from the message's start.
     */
    public static final int COLLAR_REFERENCE_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #collarReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #collarUpPrice()} starts, from the message's start.
     */
    public static final int COLLAR_UP_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #collarUpPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_UP_PRICE_DECIMALS = 6;

    /**
     * Where {@link #collarDownPrice()} starts, from the message's start.
     */
    public static final int COLLAR_DOWN_PRICE_OFFSET = 57;

    /**
     * The decimal places of {@link #collarDownPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_DOWN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #collarExtensionIndicator()} starts, from the message's start.
     */
    public static final int COLLAR_EXTENSION_INDICATOR_OFFSET = 65;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionCollarMessage() {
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
     * UTP participant or system that originated the message
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorRaw()}
     */
    public MarketCenterOriginator marketCenterOriginator() {
        return MarketCenterOriginator.get(marketCenterOriginatorRaw());
    }

    /**
     * UTP participant or system that originated the message
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_OFFSET) & 0xFF);
    }

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * Time the outbound message is produced by the SIP, nanoseconds since Epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Participant Token. Intended for UTP SIP internal use only
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantToken() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TOKEN_OFFSET);
    }

    /**
     * Security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Trading Action Sequence Number (UTP SIP internal use only)
     *
     * @return the value
     */
    public long tradingActionSequenceNumber() {
        return Codec.getIntBE(buffer, offset + TRADING_ACTION_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference price used to set collar
     *
     * @return the raw integer, the value times ten to the power of COLLAR_REFERENCE_PRICE_DECIMALS
     */
    public long collarReferencePrice() {
        return Codec.getLongBE(buffer, offset + COLLAR_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Collar Up Price
     *
     * @return the raw integer, the value times ten to the power of COLLAR_UP_PRICE_DECIMALS
     */
    public long collarUpPrice() {
        return Codec.getLongBE(buffer, offset + COLLAR_UP_PRICE_OFFSET);
    }

    /**
     * Collar Down Price
     *
     * @return the raw integer, the value times ten to the power of COLLAR_DOWN_PRICE_DECIMALS
     */
    public long collarDownPrice() {
        return Codec.getLongBE(buffer, offset + COLLAR_DOWN_PRICE_OFFSET);
    }

    /**
     * Collar Extension Indicator (0-255). Resets to 0 on each new pause event
     *
     * @return the character
     */
    public char collarExtensionIndicator() {
        return (char) (buffer.getByte(offset + COLLAR_EXTENSION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterOriginator marketCenterOriginator = marketCenterOriginator();
        if (marketCenterOriginator == null) {
            builder.append("marketCenterOriginator=").append(marketCenterOriginatorRaw());
        }
        else {
            builder.append("marketCenterOriginator=").append(marketCenterOriginator.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", tradingActionSequenceNumber=").append(tradingActionSequenceNumber());
        builder.append(", collarReferencePrice=").append(Long.toUnsignedString(collarReferencePrice()));
        builder.append(", collarUpPrice=").append(Long.toUnsignedString(collarUpPrice()));
        builder.append(", collarDownPrice=").append(Long.toUnsignedString(collarDownPrice()));
        builder.append(", collarExtensionIndicator=").append(collarExtensionIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
