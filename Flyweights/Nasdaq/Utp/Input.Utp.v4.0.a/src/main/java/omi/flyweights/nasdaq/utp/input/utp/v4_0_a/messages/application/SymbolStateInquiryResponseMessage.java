package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums.SymbolState;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.TextView;

/**
 * Represents the SymbolStateInquiryResponseMessage message from the Input protocol.
 *
 * <p>
 * Symbol State Inquiry Response Message (cS). Sent unsequenced in response to a CS inquiry. Carries next expected tradeId, next actionSequence, and the symbolState.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolStateInquiryResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol State Inquiry Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #orig()} starts, from the message's start.
     */
    public static final int ORIG_OFFSET = 0;

    /**
     * Where {@link #sipTime()} starts, from the message's start.
     */
    public static final int SIP_TIME_OFFSET = 2;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 10;

    /**
     * Where {@link #nextTradeId()} starts, from the message's start.
     */
    public static final int NEXT_TRADE_ID_OFFSET = 21;

    /**
     * Where {@link #nextActionSequence()} starts, from the message's start.
     */
    public static final int NEXT_ACTION_SEQUENCE_OFFSET = 25;

    /**
     * Where {@link #symbolState()} starts, from the message's start.
     */
    public static final int SYMBOL_STATE_OFFSET = 29;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolStateInquiryResponseMessage() {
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
     * Originating Participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orig() {
        return origView.wrap(buffer, offset + ORIG_OFFSET);
    }

    /**
     * Originating Participant
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long origRaw() {
        return (Codec.getShortBE(buffer, offset + ORIG_OFFSET) & 0xFFFFL);
    }

    /**
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTime() {
        return Codec.getLongBE(buffer, offset + SIP_TIME_OFFSET);
    }

    /**
     * Security Identifier (long form)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Next Expected Trade Id (0 for Quote lines)
     *
     * @return the value
     */
    public long nextTradeId() {
        return Codec.getIntBE(buffer, offset + NEXT_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Next Expected Action Sequence
     *
     * @return the value
     */
    public long nextActionSequence() {
        return Codec.getIntBE(buffer, offset + NEXT_ACTION_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol Trading Status (H=Halt, Q=Quotation, T=Trading, P=Volatility Pause)
     *
     * @return the value, or null when the protocol declares none for {@link #symbolStateRaw()}
     */
    public SymbolState symbolState() {
        return SymbolState.get(symbolStateRaw());
    }

    /**
     * Symbol Trading Status (H=Halt, Q=Quotation, T=Trading, P=Volatility Pause)
     *
     * @return the value as it was sent
     */
    public char symbolStateRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", sipTime=").append(sipTime());
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", nextTradeId=").append(nextTradeId());
        builder.append(", nextActionSequence=").append(nextActionSequence());
        SymbolState symbolState = symbolState();
        if (symbolState == null) {
            builder.append(", symbolState=").append(symbolStateRaw());
        }
        else {
            builder.append(", symbolState=").append(symbolState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
