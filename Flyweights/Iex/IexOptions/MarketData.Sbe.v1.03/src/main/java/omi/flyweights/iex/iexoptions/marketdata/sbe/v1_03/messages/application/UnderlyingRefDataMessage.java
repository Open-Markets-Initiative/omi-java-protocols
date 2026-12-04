package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.CloseIndicator;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.MpvGroup;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.TextView;

/**
 * Represents the UnderlyingRefDataMessage message from the MarketData protocol.
 *
 * <p>
 * UnderlyingRefDataMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingRefDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Ref Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #underlyingId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OFFSET = 8;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 28;

    /**
     * Where {@link #mpvGroup()} starts, from the message's start.
     */
    public static final int MPV_GROUP_OFFSET = 29;

    /**
     * Where {@link #closeIndicator()} starts, from the message's start.
     */
    public static final int CLOSE_INDICATOR_OFFSET = 30;

    private final TextView underlyingSymbolView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingRefDataMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * underlyingId
     *
     * @return the value
     */
    public long underlyingId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * underlyingSymbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * exchangeCode
     *
     * @return the character
     */
    public char exchangeCode() {
        return (char) (buffer.getByte(offset + EXCHANGE_CODE_OFFSET) & 0xFF);
    }

    /**
     * mpvGroup
     *
     * @return the value, or null when the protocol declares none for {@link #mpvGroupRaw()}
     */
    public MpvGroup mpvGroup() {
        return MpvGroup.get(mpvGroupRaw());
    }

    /**
     * mpvGroup
     *
     * @return the value as it was sent
     */
    public byte mpvGroupRaw() {
        return buffer.getByte(offset + MPV_GROUP_OFFSET);
    }

    /**
     * closeIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #closeIndicatorRaw()}
     */
    public CloseIndicator closeIndicator() {
        return CloseIndicator.get(closeIndicatorRaw());
    }

    /**
     * closeIndicator
     *
     * @return the value as it was sent
     */
    public byte closeIndicatorRaw() {
        return buffer.getByte(offset + CLOSE_INDICATOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", underlyingId=").append(underlyingId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", exchangeCode=").append(exchangeCode());
        MpvGroup mpvGroup = mpvGroup();
        if (mpvGroup == null) {
            builder.append(", mpvGroup=").append(mpvGroupRaw());
        }
        else {
            builder.append(", mpvGroup=").append(mpvGroup.name());
        }
        CloseIndicator closeIndicator = closeIndicator();
        if (closeIndicator == null) {
            builder.append(", closeIndicator=").append(closeIndicatorRaw());
        }
        else {
            builder.append(", closeIndicator=").append(closeIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
