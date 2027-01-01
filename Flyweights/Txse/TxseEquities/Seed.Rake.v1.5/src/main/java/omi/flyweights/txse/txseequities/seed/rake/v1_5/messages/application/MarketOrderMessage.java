package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MarketOrderSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MarketOrderSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the MarketOrderMessage message from the Seed protocol.
 *
 * <p>
 * Client-specified market order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Order Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 18;

    /**
     * Where {@link #marketOrderPresenceBits()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 2;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 10;

    /**
     * Where {@link #marketOrderBitFields()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_BIT_FIELDS_OFFSET = 14;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 16;

    /**
     * Where {@link #marketOrderSelfMatchScope()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_SELF_MATCH_SCOPE_OFFSET = 18;

    private final TextView marketOrderMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketOrderMemberGroupView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketOrderLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketOrderMessage() {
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
        if (hasMarketOrderSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderUserData()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderLocateBroker()) {
            length += 4;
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
    public short marketOrderPresenceBits() {
        return Codec.getShortLE(buffer, offset + MARKET_ORDER_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when marketOrderSelfMatchScope is present.
     *
     * @return bit 0 of {@link #marketOrderPresenceBits()}
     */
    public boolean marketOrderPresenceBitsHasMarketOrderSelfMatchScope() {
        return (marketOrderPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when marketOrderSelfMatchInstruction is present.
     *
     * @return bit 1 of {@link #marketOrderPresenceBits()}
     */
    public boolean marketOrderPresenceBitsHasMarketOrderSelfMatchInstruction() {
        return ((marketOrderPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when marketOrderUserData is present.
     *
     * @return bit 2 of {@link #marketOrderPresenceBits()}
     */
    public boolean marketOrderPresenceBitsHasMarketOrderUserData() {
        return ((marketOrderPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when marketOrderMpid is present.
     *
     * @return bit 3 of {@link #marketOrderPresenceBits()}
     */
    public boolean marketOrderPresenceBitsHasMarketOrderMpid() {
        return ((marketOrderPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when marketOrderMemberGroup is present.
     *
     * @return bit 4 of {@link #marketOrderPresenceBits()}
     */
    public boolean marketOrderPresenceBitsHasMarketOrderMemberGroup() {
        return ((marketOrderPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when marketOrderLocateBroker is present.
     *
     * @return bit 5 of {@link #marketOrderPresenceBits()}
     */
    public boolean marketOrderPresenceBitsHasMarketOrderLocateBroker() {
        return ((marketOrderPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 6 through 15 of {@link #marketOrderPresenceBits()}
     */
    public int marketOrderPresenceBitsReserved() {
        return (int) ((marketOrderPresenceBits() >>> 6) & 0x3FFL);
    }

    /**
     * Client-specified order identifier that must increase with each new order.
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Order quantity.
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Bitfield used in MarketOrder, MarketOrderAccepted, and MarketOrderRejected messages.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short marketOrderBitFields() {
        return Codec.getShortLE(buffer, offset + MARKET_ORDER_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #marketOrderBitFields()}
     */
    public int marketOrderBitFieldsSide() {
        return (int) (marketOrderBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #marketOrderBitFields()}
     */
    public boolean marketOrderBitFieldsIsLocateRequired() {
        return ((marketOrderBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Enum TimeInForce.
     *
     * @return bits 4 through 7 of {@link #marketOrderBitFields()}
     */
    public int marketOrderBitFieldsTimeInForce() {
        return (int) ((marketOrderBitFields() >>> 4) & 0xFL);
    }

    /**
     * Enum OrderCapacity.
     *
     * @return bits 8 through 10 of {@link #marketOrderBitFields()}
     */
    public int marketOrderBitFieldsOrderCapacity() {
        return (int) ((marketOrderBitFields() >>> 8) & 0x7L);
    }

    /**
     * Reserved for the future.
     *
     * @return bits 11 through 15 of {@link #marketOrderBitFields()}
     */
    public int marketOrderBitFieldsReserved() {
        return (int) ((marketOrderBitFields() >>> 11) & 0x1FL);
    }

    /**
     * Symbol identifier.
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Gets whether {@link #marketOrderSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderSelfMatchScope() {
        return marketOrderPresenceBitsHasMarketOrderSelfMatchScope();
    }

    /**
     * Enum MarketOrderSelfMatchScope.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasMarketOrderSelfMatchScope()} says it is not on the wire
     */
    public MarketOrderSelfMatchScope marketOrderSelfMatchScope() {
        return MarketOrderSelfMatchScope.get(marketOrderSelfMatchScopeRaw());
    }

    /**
     * Enum MarketOrderSelfMatchScope.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMarketOrderSelfMatchScope()} says it is not on the wire
     */
    public byte marketOrderSelfMatchScopeRaw() {
        if (!hasMarketOrderSelfMatchScope()) {
            throw new IllegalStateException("Market Order Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + MARKET_ORDER_SELF_MATCH_SCOPE_OFFSET);
    }

    /**
     * Gets whether {@link #marketOrderSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderSelfMatchInstruction() {
        return marketOrderPresenceBitsHasMarketOrderSelfMatchInstruction();
    }

    /**
     * Enum MarketOrderSelfMatchInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasMarketOrderSelfMatchInstruction()} says it is not on the wire
     */
    public MarketOrderSelfMatchInstruction marketOrderSelfMatchInstruction() {
        return MarketOrderSelfMatchInstruction.get(marketOrderSelfMatchInstructionRaw());
    }

    /**
     * Enum MarketOrderSelfMatchInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMarketOrderSelfMatchInstruction()} says it is not on the wire
     */
    public byte marketOrderSelfMatchInstructionRaw() {
        if (!hasMarketOrderSelfMatchInstruction()) {
            throw new IllegalStateException("Market Order Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfMarketOrderSelfMatchInstruction());
    }

    private int offsetOfMarketOrderSelfMatchInstruction() {
        return 18 + (hasMarketOrderSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #marketOrderUserData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderUserData() {
        return marketOrderPresenceBitsHasMarketOrderUserData();
    }

    /**
     * Pass-through field for use by clients, not used by the Exchange.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMarketOrderUserData()} says it is not on the wire
     */
    public long marketOrderUserData() {
        if (!hasMarketOrderUserData()) {
            throw new IllegalStateException("Market Order User Data is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfMarketOrderUserData());
    }

    private int offsetOfMarketOrderUserData() {
        return 18 + (hasMarketOrderSelfMatchScope() ? 1 : 0) + (hasMarketOrderSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #marketOrderMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderMpid() {
        return marketOrderPresenceBitsHasMarketOrderMpid();
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderMpid()} says it is not on the wire
     */
    public TextView marketOrderMpid() {
        if (!hasMarketOrderMpid()) {
            throw new IllegalStateException("Market Order Mpid is not on the wire");
        }
        return marketOrderMpidView.wrap(buffer, offset + offsetOfMarketOrderMpid());
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderMpid()} says it is not on the wire
     */
    public long marketOrderMpidRaw() {
        if (!hasMarketOrderMpid()) {
            throw new IllegalStateException("Market Order Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfMarketOrderMpid()) & 0xFFFFFFFFL);
    }

    private int offsetOfMarketOrderMpid() {
        return 18 + (hasMarketOrderSelfMatchScope() ? 1 : 0) + (hasMarketOrderSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderUserData() ? 8 : 0);
    }

    /**
     * Gets whether {@link #marketOrderMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderMemberGroup() {
        return marketOrderPresenceBitsHasMarketOrderMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderMemberGroup()} says it is not on the wire
     */
    public TextView marketOrderMemberGroup() {
        if (!hasMarketOrderMemberGroup()) {
            throw new IllegalStateException("Market Order Member Group is not on the wire");
        }
        return marketOrderMemberGroupView.wrap(buffer, offset + offsetOfMarketOrderMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderMemberGroup()} says it is not on the wire
     */
    public long marketOrderMemberGroupRaw() {
        if (!hasMarketOrderMemberGroup()) {
            throw new IllegalStateException("Market Order Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMarketOrderMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfMarketOrderMemberGroup() {
        return 18 + (hasMarketOrderSelfMatchScope() ? 1 : 0) + (hasMarketOrderSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderUserData() ? 8 : 0) + (hasMarketOrderMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #marketOrderLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderLocateBroker() {
        return marketOrderPresenceBitsHasMarketOrderLocateBroker();
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderLocateBroker()} says it is not on the wire
     */
    public TextView marketOrderLocateBroker() {
        if (!hasMarketOrderLocateBroker()) {
            throw new IllegalStateException("Market Order Locate Broker is not on the wire");
        }
        return marketOrderLocateBrokerView.wrap(buffer, offset + offsetOfMarketOrderLocateBroker());
    }

    /**
     * Identifies the broker that has loaned the stock to settle the short sale.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderLocateBroker()} says it is not on the wire
     */
    public long marketOrderLocateBrokerRaw() {
        if (!hasMarketOrderLocateBroker()) {
            throw new IllegalStateException("Market Order Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfMarketOrderLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfMarketOrderLocateBroker() {
        return 18 + (hasMarketOrderSelfMatchScope() ? 1 : 0) + (hasMarketOrderSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderUserData() ? 8 : 0) + (hasMarketOrderMpid() ? 4 : 0) + (hasMarketOrderMemberGroup() ? 2 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketOrderPresenceBits=").append(marketOrderPresenceBits());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", marketOrderBitFields=").append(marketOrderBitFields());
        builder.append(", symbolId=").append(symbolId());
        if (hasMarketOrderSelfMatchScope()) {
            MarketOrderSelfMatchScope marketOrderSelfMatchScope = marketOrderSelfMatchScope();
            if (marketOrderSelfMatchScope == null) {
                builder.append(", marketOrderSelfMatchScope=").append(marketOrderSelfMatchScopeRaw());
            }
            else {
                builder.append(", marketOrderSelfMatchScope=").append(marketOrderSelfMatchScope.name());
            }
        }
        if (hasMarketOrderSelfMatchInstruction()) {
            MarketOrderSelfMatchInstruction marketOrderSelfMatchInstruction = marketOrderSelfMatchInstruction();
            if (marketOrderSelfMatchInstruction == null) {
                builder.append(", marketOrderSelfMatchInstruction=").append(marketOrderSelfMatchInstructionRaw());
            }
            else {
                builder.append(", marketOrderSelfMatchInstruction=").append(marketOrderSelfMatchInstruction.name());
            }
        }
        if (hasMarketOrderUserData()) {
            builder.append(", marketOrderUserData=").append(marketOrderUserData());
        }
        if (hasMarketOrderMpid()) {
            builder.append(", marketOrderMpid=").append(marketOrderMpid());
        }
        if (hasMarketOrderMemberGroup()) {
            builder.append(", marketOrderMemberGroup=").append(marketOrderMemberGroup());
        }
        if (hasMarketOrderLocateBroker()) {
            builder.append(", marketOrderLocateBroker=").append(marketOrderLocateBroker());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
