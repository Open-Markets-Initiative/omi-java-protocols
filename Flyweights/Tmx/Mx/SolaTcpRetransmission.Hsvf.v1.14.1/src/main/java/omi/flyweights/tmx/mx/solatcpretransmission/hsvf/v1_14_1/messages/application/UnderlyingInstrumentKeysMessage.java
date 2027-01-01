package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.TextView;

/**
 * Represents the UnderlyingInstrumentKeysMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * The 'Underlying Instrument Keys' message will be the first messages sent during the day. There is no 'Underlying Summary' message attached to the 'Instrument Keys' messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingInstrumentKeysMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Instrument Keys Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #groupInstrument()} starts, from the message's start.
     */
    public static final int GROUP_INSTRUMENT_OFFSET = 1;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 3;

    /**
     * Where {@link #instrumentExternalCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_EXTERNAL_CODE_OFFSET = 7;

    /**
     * Where {@link #marketFlowIndicator()} starts, from the message's start.
     */
    public static final int MARKET_FLOW_INDICATOR_OFFSET = 37;

    private final TextView groupInstrumentView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView instrumentExternalCodeView = new TextView(30, (byte) ' ', false, true);

    private final TextView marketFlowIndicatorView = new TextView(2, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingInstrumentKeysMessage() {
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
     * Exchange on which the trade occurred
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * Exchange on which the trade occurred
     *
     * @return the value as it was sent
     */
    public char exchangeIdRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * group of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView groupInstrument() {
        return groupInstrumentView.wrap(buffer, offset + GROUP_INSTRUMENT_OFFSET);
    }

    /**
     * group of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupInstrumentRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_INSTRUMENT_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * External identifier used by traders when entering an order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentExternalCode() {
        return instrumentExternalCodeView.wrap(buffer, offset + INSTRUMENT_EXTERNAL_CODE_OFFSET);
    }

    /**
     * Defines the type of instruments
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketFlowIndicator() {
        return marketFlowIndicatorView.wrap(buffer, offset + MARKET_FLOW_INDICATOR_OFFSET);
    }

    /**
     * Defines the type of instruments
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketFlowIndicatorRaw() {
        return (Codec.getShortBE(buffer, offset + MARKET_FLOW_INDICATOR_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append("exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append("exchangeId=").append(exchangeId.name());
        }
        builder.append(", groupInstrument=").append(groupInstrument());
        builder.append(", instrument=").append(instrument());
        builder.append(", instrumentExternalCode=").append(instrumentExternalCode());
        builder.append(", marketFlowIndicator=").append(marketFlowIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
