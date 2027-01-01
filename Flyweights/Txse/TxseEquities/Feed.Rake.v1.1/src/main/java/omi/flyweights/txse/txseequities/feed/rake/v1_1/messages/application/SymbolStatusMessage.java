package omi.flyweights.txse.txseequities.feed.rake.v1_1.messages.application;

import omi.flyweights.txse.txseequities.feed.rake.v1_1.enums.ShortSaleRestrictionState;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.enums.SymbolStatusOperationalHaltReason;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.enums.SymbolStatusRegulatoryHaltReason;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.enums.SymbolTradingState;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Codec;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Flyweight;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Message;

/**
 * Represents the SymbolStatusMessage message from the Feed protocol.
 *
 * <p>
 * Symbol-specific trading status representing the current state and restrictions for an individual security. A SymbolStatus is sent for every symbol, including those that open in the TRADING state. Clients must treat a symbol as operationally HALTED while awaiting the first SymbolStatus. Subsequent SymbolStatus messages are sent whenever the trading state or short-sale restriction changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Status Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 13;

    /**
     * Where {@link #symbolStatusPresenceBits()} starts, from the message's start.
     */
    public static final int SYMBOL_STATUS_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 1;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 9;

    /**
     * Where {@link #symbolTradingState()} starts, from the message's start.
     */
    public static final int SYMBOL_TRADING_STATE_OFFSET = 11;

    /**
     * Where {@link #shortSaleRestrictionState()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_STATE_OFFSET = 12;

    /**
     * Where {@link #symbolStatusOperationalHaltReason()} starts, from the message's start.
     */
    public static final int SYMBOL_STATUS_OPERATIONAL_HALT_REASON_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolStatusMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolStatusOperationalHaltReason()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolStatusRegulatoryHaltReason()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Presence bit flags for optional fields in the enclosing message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte symbolStatusPresenceBits() {
        return buffer.getByte(offset + SYMBOL_STATUS_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when symbolStatusOperationalHaltReason is present.
     *
     * @return bit 0 of {@link #symbolStatusPresenceBits()}
     */
    public boolean symbolStatusPresenceBitsHasSymbolStatusOperationalHaltReason() {
        return (symbolStatusPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when symbolStatusRegulatoryHaltReason is present.
     *
     * @return bit 1 of {@link #symbolStatusPresenceBits()}
     */
    public boolean symbolStatusPresenceBitsHasSymbolStatusRegulatoryHaltReason() {
        return ((symbolStatusPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 2 through 7 of {@link #symbolStatusPresenceBits()}
     */
    public int symbolStatusPresenceBitsReserved() {
        return (int) ((symbolStatusPresenceBits() >>> 2) & 0x3FL);
    }

    /**
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Enum SymbolTradingState. Symbol-specific trading state indicating current availability.
     *
     * @return the value, or null when the protocol declares none for {@link #symbolTradingStateRaw()}
     */
    public SymbolTradingState symbolTradingState() {
        return SymbolTradingState.get(symbolTradingStateRaw());
    }

    /**
     * Enum SymbolTradingState. Symbol-specific trading state indicating current availability.
     *
     * @return the value as it was sent
     */
    public byte symbolTradingStateRaw() {
        return buffer.getByte(offset + SYMBOL_TRADING_STATE_OFFSET);
    }

    /**
     * Enum ShortSaleRestrictionState. Short sale restriction state under SEC Rule 201.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionStateRaw()}
     */
    public ShortSaleRestrictionState shortSaleRestrictionState() {
        return ShortSaleRestrictionState.get(shortSaleRestrictionStateRaw());
    }

    /**
     * Enum ShortSaleRestrictionState. Short sale restriction state under SEC Rule 201.
     *
     * @return the value as it was sent
     */
    public byte shortSaleRestrictionStateRaw() {
        return buffer.getByte(offset + SHORT_SALE_RESTRICTION_STATE_OFFSET);
    }

    /**
     * Gets whether {@link #symbolStatusOperationalHaltReason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolStatusOperationalHaltReason() {
        return symbolStatusPresenceBitsHasSymbolStatusOperationalHaltReason();
    }

    /**
     * Enum SymbolStatusOperationalHaltReason. Operational and technical reasons for trading halts initiated by the Exchange.
     *
     * @return the value, or null when the protocol declares none for {@link #symbolStatusOperationalHaltReasonRaw()}
     * @throws IllegalStateException when {@link #hasSymbolStatusOperationalHaltReason()} says it is not on the wire
     */
    public SymbolStatusOperationalHaltReason symbolStatusOperationalHaltReason() {
        return SymbolStatusOperationalHaltReason.get(symbolStatusOperationalHaltReasonRaw());
    }

    /**
     * Enum SymbolStatusOperationalHaltReason. Operational and technical reasons for trading halts initiated by the Exchange.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSymbolStatusOperationalHaltReason()} says it is not on the wire
     */
    public byte symbolStatusOperationalHaltReasonRaw() {
        if (!hasSymbolStatusOperationalHaltReason()) {
            throw new IllegalStateException("Symbol Status Operational Halt Reason is not on the wire");
        }
        return buffer.getByte(offset + SYMBOL_STATUS_OPERATIONAL_HALT_REASON_OFFSET);
    }

    /**
     * Gets whether {@link #symbolStatusRegulatoryHaltReason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolStatusRegulatoryHaltReason() {
        return symbolStatusPresenceBitsHasSymbolStatusRegulatoryHaltReason();
    }

    /**
     * Enum SymbolStatusRegulatoryHaltReason. Regulatory reasons for trading halts and pauses.
     *
     * @return the value, or null when the protocol declares none for {@link #symbolStatusRegulatoryHaltReasonRaw()}
     * @throws IllegalStateException when {@link #hasSymbolStatusRegulatoryHaltReason()} says it is not on the wire
     */
    public SymbolStatusRegulatoryHaltReason symbolStatusRegulatoryHaltReason() {
        return SymbolStatusRegulatoryHaltReason.get(symbolStatusRegulatoryHaltReasonRaw());
    }

    /**
     * Enum SymbolStatusRegulatoryHaltReason. Regulatory reasons for trading halts and pauses.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSymbolStatusRegulatoryHaltReason()} says it is not on the wire
     */
    public byte symbolStatusRegulatoryHaltReasonRaw() {
        if (!hasSymbolStatusRegulatoryHaltReason()) {
            throw new IllegalStateException("Symbol Status Regulatory Halt Reason is not on the wire");
        }
        return buffer.getByte(offset + offsetOfSymbolStatusRegulatoryHaltReason());
    }

    private int offsetOfSymbolStatusRegulatoryHaltReason() {
        return 13 + (hasSymbolStatusOperationalHaltReason() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolStatusPresenceBits=").append(symbolStatusPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        SymbolTradingState symbolTradingState = symbolTradingState();
        if (symbolTradingState == null) {
            builder.append(", symbolTradingState=").append(symbolTradingStateRaw());
        }
        else {
            builder.append(", symbolTradingState=").append(symbolTradingState.name());
        }
        ShortSaleRestrictionState shortSaleRestrictionState = shortSaleRestrictionState();
        if (shortSaleRestrictionState == null) {
            builder.append(", shortSaleRestrictionState=").append(shortSaleRestrictionStateRaw());
        }
        else {
            builder.append(", shortSaleRestrictionState=").append(shortSaleRestrictionState.name());
        }
        if (hasSymbolStatusOperationalHaltReason()) {
            SymbolStatusOperationalHaltReason symbolStatusOperationalHaltReason = symbolStatusOperationalHaltReason();
            if (symbolStatusOperationalHaltReason == null) {
                builder.append(", symbolStatusOperationalHaltReason=").append(symbolStatusOperationalHaltReasonRaw());
            }
            else {
                builder.append(", symbolStatusOperationalHaltReason=").append(symbolStatusOperationalHaltReason.name());
            }
        }
        if (hasSymbolStatusRegulatoryHaltReason()) {
            SymbolStatusRegulatoryHaltReason symbolStatusRegulatoryHaltReason = symbolStatusRegulatoryHaltReason();
            if (symbolStatusRegulatoryHaltReason == null) {
                builder.append(", symbolStatusRegulatoryHaltReason=").append(symbolStatusRegulatoryHaltReasonRaw());
            }
            else {
                builder.append(", symbolStatusRegulatoryHaltReason=").append(symbolStatusRegulatoryHaltReason.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
