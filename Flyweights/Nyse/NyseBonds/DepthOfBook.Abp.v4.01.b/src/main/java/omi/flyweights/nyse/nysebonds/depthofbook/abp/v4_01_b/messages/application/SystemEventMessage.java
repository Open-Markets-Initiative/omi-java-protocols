package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.EventCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums.SystemCode;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Codec;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Flyweight;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.TextView;

/**
 * Represents the SystemEventMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent to indicate a special system event to an order book. The Event Code says what happened and the System Code which book is affected. Also carries the next sequence number subscribers should expect, which is generally the current one plus one but may restart at 1.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #nextExpectedSequenceNumber()} starts, from the message's start.
     */
    public static final int NEXT_EXPECTED_SEQUENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 12;

    /**
     * Where {@link #systemCode()} starts, from the message's start.
     */
    public static final int SYSTEM_CODE_OFFSET = 13;

    /**
     * Where {@link #nyseBondSymbol()} starts, from the message's start.
     */
    public static final int NYSE_BOND_SYMBOL_OFFSET = 14;

    /**
     * Where {@link #cusipIsin()} starts, from the message's start.
     */
    public static final int CUSIP_ISIN_OFFSET = 36;

    /**
     * Where {@link #paddingAscii()} starts, from the message's start.
     */
    public static final int PADDING_ASCII_OFFSET = 50;

    private final TextView nyseBondSymbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView cusipIsinView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView paddingAsciiView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemEventMessage() {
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
     * Message creation timestamp in milliseconds since midnight.
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message sequence number, 1 to 2147483647.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The sequence number that subscribers should expect next.
     *
     * @return the value
     */
    public long nextExpectedSequenceNumber() {
        return Codec.getIntBE(buffer, offset + NEXT_EXPECTED_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * What type of event has occurred.
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * What type of event has occurred.
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Which order book this order belongs to.
     *
     * @return the value, or null when the protocol declares none for {@link #systemCodeRaw()}
     */
    public SystemCode systemCode() {
        return SystemCode.get(systemCodeRaw());
    }

    /**
     * Which order book this order belongs to.
     *
     * @return the value as it was sent
     */
    public char systemCodeRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_CODE_OFFSET) & 0xFF);
    }

    /**
     * A Nyse Bonds specific identity for this bond.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nyseBondSymbol() {
        return nyseBondSymbolView.wrap(buffer, offset + NYSE_BOND_SYMBOL_OFFSET);
    }

    /**
     * Cusip or Isin for the bond. Null unless the client requested the data and holds a licence.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusipIsin() {
        return cusipIsinView.wrap(buffer, offset + CUSIP_ISIN_OFFSET);
    }

    /**
     * Not used.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView paddingAscii() {
        return paddingAsciiView.wrap(buffer, offset + PADDING_ASCII_OFFSET);
    }

    /**
     * Not used.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long paddingAsciiRaw() {
        return (Codec.getShortBE(buffer, offset + PADDING_ASCII_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", nextExpectedSequenceNumber=").append(nextExpectedSequenceNumber());
        EventCode eventCode = eventCode();
        if (eventCode == null) {
            builder.append(", eventCode=").append(eventCodeRaw());
        }
        else {
            builder.append(", eventCode=").append(eventCode.name());
        }
        SystemCode systemCode = systemCode();
        if (systemCode == null) {
            builder.append(", systemCode=").append(systemCodeRaw());
        }
        else {
            builder.append(", systemCode=").append(systemCode.name());
        }
        builder.append(", nyseBondSymbol=").append(nyseBondSymbol());
        builder.append(", cusipIsin=").append(cusipIsin());
        builder.append(", paddingAscii=").append(paddingAscii());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
