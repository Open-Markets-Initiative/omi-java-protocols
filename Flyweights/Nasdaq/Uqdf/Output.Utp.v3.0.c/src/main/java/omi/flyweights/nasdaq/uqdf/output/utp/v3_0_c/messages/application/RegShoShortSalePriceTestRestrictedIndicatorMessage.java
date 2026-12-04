package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.enums.MarketCenterOriginator;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.enums.RegShoAction;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.types.Message;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_c.types.TextView;

/**
 * Represents the RegShoShortSalePriceTestRestrictedIndicatorMessage message from the Output protocol.
 *
 * <p>
 * Reg SHO Restriction Indicator Message indicating the Rule 201 status for NASDAQ-listed securities
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RegShoShortSalePriceTestRestrictedIndicatorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reg Sho Short Sale Price Test Restricted Indicator Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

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
     * Where {@link #regShoAction()} starts, from the message's start.
     */
    public static final int REG_SHO_ACTION_OFFSET = 37;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RegShoShortSalePriceTestRestrictedIndicatorMessage() {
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
     * Reg SHO Action Code
     *
     * @return the value, or null when the protocol declares none for {@link #regShoActionRaw()}
     */
    public RegShoAction regShoAction() {
        return RegShoAction.get(regShoActionRaw());
    }

    /**
     * Reg SHO Action Code
     *
     * @return the value as it was sent
     */
    public char regShoActionRaw() {
        return (char) (buffer.getByte(offset + REG_SHO_ACTION_OFFSET) & 0xFF);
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
        RegShoAction regShoAction = regShoAction();
        if (regShoAction == null) {
            builder.append(", regShoAction=").append(regShoActionRaw());
        }
        else {
            builder.append(", regShoAction=").append(regShoAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
