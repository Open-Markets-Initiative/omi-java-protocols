package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MarketOrderAcceptedSelfMatchInstruction;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.MarketOrderAcceptedSelfMatchScope;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.TextView;

/**
 * Represents the MarketOrderAcceptedMessage message from the Seed protocol.
 *
 * <p>
 * Acknowledges acceptance of a submitted MarketOrder.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketOrderAcceptedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Order Accepted Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 34;

    /**
     * Where {@link #marketOrderAcceptedPresenceBits()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_ACCEPTED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 2;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 18;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 26;

    /**
     * Where {@link #marketOrderAcceptedBitFields()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_ACCEPTED_BIT_FIELDS_OFFSET = 30;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 32;

    /**
     * Where {@link #marketOrderAcceptedSelfMatchScope()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_ACCEPTED_SELF_MATCH_SCOPE_OFFSET = 34;

    private final TextView marketOrderAcceptedMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketOrderAcceptedMemberGroupView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketOrderAcceptedLocateBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketOrderAcceptedMessage() {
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
        if (hasMarketOrderAcceptedSelfMatchScope()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderAcceptedSelfMatchInstruction()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderAcceptedUserData()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderAcceptedMpid()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderAcceptedMemberGroup()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMarketOrderAcceptedLocateBroker()) {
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
    public short marketOrderAcceptedPresenceBits() {
        return Codec.getShortLE(buffer, offset + MARKET_ORDER_ACCEPTED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when marketOrderAcceptedSelfMatchScope is present.
     *
     * @return bit 0 of {@link #marketOrderAcceptedPresenceBits()}
     */
    public boolean marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedSelfMatchScope() {
        return (marketOrderAcceptedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when marketOrderAcceptedSelfMatchInstruction is present.
     *
     * @return bit 1 of {@link #marketOrderAcceptedPresenceBits()}
     */
    public boolean marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedSelfMatchInstruction() {
        return ((marketOrderAcceptedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when marketOrderAcceptedUserData is present.
     *
     * @return bit 2 of {@link #marketOrderAcceptedPresenceBits()}
     */
    public boolean marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedUserData() {
        return ((marketOrderAcceptedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Set when marketOrderAcceptedMpid is present.
     *
     * @return bit 3 of {@link #marketOrderAcceptedPresenceBits()}
     */
    public boolean marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedMpid() {
        return ((marketOrderAcceptedPresenceBits() >>> 3) & 1L) != 0L;
    }

    /**
     * Set when marketOrderAcceptedMemberGroup is present.
     *
     * @return bit 4 of {@link #marketOrderAcceptedPresenceBits()}
     */
    public boolean marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedMemberGroup() {
        return ((marketOrderAcceptedPresenceBits() >>> 4) & 1L) != 0L;
    }

    /**
     * Set when marketOrderAcceptedLocateBroker is present.
     *
     * @return bit 5 of {@link #marketOrderAcceptedPresenceBits()}
     */
    public boolean marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedLocateBroker() {
        return ((marketOrderAcceptedPresenceBits() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 6 through 15 of {@link #marketOrderAcceptedPresenceBits()}
     */
    public int marketOrderAcceptedPresenceBitsReserved() {
        return (int) ((marketOrderAcceptedPresenceBits() >>> 6) & 0x3FFL);
    }

    /**
     * Transaction time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Exchange-assigned order identifier.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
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
    public short marketOrderAcceptedBitFields() {
        return Codec.getShortLE(buffer, offset + MARKET_ORDER_ACCEPTED_BIT_FIELDS_OFFSET);
    }

    /**
     * Enum Side.
     *
     * @return bits 0 through 2 of {@link #marketOrderAcceptedBitFields()}
     */
    public int marketOrderAcceptedBitFieldsSide() {
        return (int) (marketOrderAcceptedBitFields() & 0x7L);
    }

    /**
     * True if a locate is required for short-sale, false otherwise.
     *
     * @return bit 3 of {@link #marketOrderAcceptedBitFields()}
     */
    public boolean marketOrderAcceptedBitFieldsIsLocateRequired() {
        return ((marketOrderAcceptedBitFields() >>> 3) & 1L) != 0L;
    }

    /**
     * Enum TimeInForce.
     *
     * @return bits 4 through 7 of {@link #marketOrderAcceptedBitFields()}
     */
    public int marketOrderAcceptedBitFieldsTimeInForce() {
        return (int) ((marketOrderAcceptedBitFields() >>> 4) & 0xFL);
    }

    /**
     * Enum OrderCapacity.
     *
     * @return bits 8 through 10 of {@link #marketOrderAcceptedBitFields()}
     */
    public int marketOrderAcceptedBitFieldsOrderCapacity() {
        return (int) ((marketOrderAcceptedBitFields() >>> 8) & 0x7L);
    }

    /**
     * Reserved for the future.
     *
     * @return bits 11 through 15 of {@link #marketOrderAcceptedBitFields()}
     */
    public int marketOrderAcceptedBitFieldsReserved() {
        return (int) ((marketOrderAcceptedBitFields() >>> 11) & 0x1FL);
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
     * Gets whether {@link #marketOrderAcceptedSelfMatchScope()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderAcceptedSelfMatchScope() {
        return marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedSelfMatchScope();
    }

    /**
     * Enum MarketOrderAcceptedSelfMatchScope.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderAcceptedSelfMatchScopeRaw()}
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedSelfMatchScope()} says it is not on the wire
     */
    public MarketOrderAcceptedSelfMatchScope marketOrderAcceptedSelfMatchScope() {
        return MarketOrderAcceptedSelfMatchScope.get(marketOrderAcceptedSelfMatchScopeRaw());
    }

    /**
     * Enum MarketOrderAcceptedSelfMatchScope.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedSelfMatchScope()} says it is not on the wire
     */
    public byte marketOrderAcceptedSelfMatchScopeRaw() {
        if (!hasMarketOrderAcceptedSelfMatchScope()) {
            throw new IllegalStateException("Market Order Accepted Self Match Scope is not on the wire");
        }
        return buffer.getByte(offset + MARKET_ORDER_ACCEPTED_SELF_MATCH_SCOPE_OFFSET);
    }

    /**
     * Gets whether {@link #marketOrderAcceptedSelfMatchInstruction()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderAcceptedSelfMatchInstruction() {
        return marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedSelfMatchInstruction();
    }

    /**
     * Enum MarketOrderAcceptedSelfMatchInstruction.
     *
     * @return the value, or null when the protocol declares none for {@link #marketOrderAcceptedSelfMatchInstructionRaw()}
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedSelfMatchInstruction()} says it is not on the wire
     */
    public MarketOrderAcceptedSelfMatchInstruction marketOrderAcceptedSelfMatchInstruction() {
        return MarketOrderAcceptedSelfMatchInstruction.get(marketOrderAcceptedSelfMatchInstructionRaw());
    }

    /**
     * Enum MarketOrderAcceptedSelfMatchInstruction.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedSelfMatchInstruction()} says it is not on the wire
     */
    public byte marketOrderAcceptedSelfMatchInstructionRaw() {
        if (!hasMarketOrderAcceptedSelfMatchInstruction()) {
            throw new IllegalStateException("Market Order Accepted Self Match Instruction is not on the wire");
        }
        return buffer.getByte(offset + offsetOfMarketOrderAcceptedSelfMatchInstruction());
    }

    private int offsetOfMarketOrderAcceptedSelfMatchInstruction() {
        return 34 + (hasMarketOrderAcceptedSelfMatchScope() ? 1 : 0);
    }

    /**
     * Gets whether {@link #marketOrderAcceptedUserData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderAcceptedUserData() {
        return marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedUserData();
    }

    /**
     * Pass-through field.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedUserData()} says it is not on the wire
     */
    public long marketOrderAcceptedUserData() {
        if (!hasMarketOrderAcceptedUserData()) {
            throw new IllegalStateException("Market Order Accepted User Data is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfMarketOrderAcceptedUserData());
    }

    private int offsetOfMarketOrderAcceptedUserData() {
        return 34 + (hasMarketOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasMarketOrderAcceptedSelfMatchInstruction() ? 1 : 0);
    }

    /**
     * Gets whether {@link #marketOrderAcceptedMpid()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderAcceptedMpid() {
        return marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedMpid();
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedMpid()} says it is not on the wire
     */
    public TextView marketOrderAcceptedMpid() {
        if (!hasMarketOrderAcceptedMpid()) {
            throw new IllegalStateException("Market Order Accepted Mpid is not on the wire");
        }
        return marketOrderAcceptedMpidView.wrap(buffer, offset + offsetOfMarketOrderAcceptedMpid());
    }

    /**
     * Market Participant Identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedMpid()} says it is not on the wire
     */
    public long marketOrderAcceptedMpidRaw() {
        if (!hasMarketOrderAcceptedMpid()) {
            throw new IllegalStateException("Market Order Accepted Mpid is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfMarketOrderAcceptedMpid()) & 0xFFFFFFFFL);
    }

    private int offsetOfMarketOrderAcceptedMpid() {
        return 34 + (hasMarketOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasMarketOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderAcceptedUserData() ? 8 : 0);
    }

    /**
     * Gets whether {@link #marketOrderAcceptedMemberGroup()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderAcceptedMemberGroup() {
        return marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedMemberGroup();
    }

    /**
     * Member supplied grouping.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedMemberGroup()} says it is not on the wire
     */
    public TextView marketOrderAcceptedMemberGroup() {
        if (!hasMarketOrderAcceptedMemberGroup()) {
            throw new IllegalStateException("Market Order Accepted Member Group is not on the wire");
        }
        return marketOrderAcceptedMemberGroupView.wrap(buffer, offset + offsetOfMarketOrderAcceptedMemberGroup());
    }

    /**
     * Member supplied grouping.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedMemberGroup()} says it is not on the wire
     */
    public long marketOrderAcceptedMemberGroupRaw() {
        if (!hasMarketOrderAcceptedMemberGroup()) {
            throw new IllegalStateException("Market Order Accepted Member Group is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMarketOrderAcceptedMemberGroup()) & 0xFFFFL);
    }

    private int offsetOfMarketOrderAcceptedMemberGroup() {
        return 34 + (hasMarketOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasMarketOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderAcceptedUserData() ? 8 : 0) + (hasMarketOrderAcceptedMpid() ? 4 : 0);
    }

    /**
     * Gets whether {@link #marketOrderAcceptedLocateBroker()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketOrderAcceptedLocateBroker() {
        return marketOrderAcceptedPresenceBitsHasMarketOrderAcceptedLocateBroker();
    }

    /**
     * Locate broker.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedLocateBroker()} says it is not on the wire
     */
    public TextView marketOrderAcceptedLocateBroker() {
        if (!hasMarketOrderAcceptedLocateBroker()) {
            throw new IllegalStateException("Market Order Accepted Locate Broker is not on the wire");
        }
        return marketOrderAcceptedLocateBrokerView.wrap(buffer, offset + offsetOfMarketOrderAcceptedLocateBroker());
    }

    /**
     * Locate broker.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketOrderAcceptedLocateBroker()} says it is not on the wire
     */
    public long marketOrderAcceptedLocateBrokerRaw() {
        if (!hasMarketOrderAcceptedLocateBroker()) {
            throw new IllegalStateException("Market Order Accepted Locate Broker is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfMarketOrderAcceptedLocateBroker()) & 0xFFFFFFFFL);
    }

    private int offsetOfMarketOrderAcceptedLocateBroker() {
        return 34 + (hasMarketOrderAcceptedSelfMatchScope() ? 1 : 0) + (hasMarketOrderAcceptedSelfMatchInstruction() ? 1 : 0) + (hasMarketOrderAcceptedUserData() ? 8 : 0) + (hasMarketOrderAcceptedMpid() ? 4 : 0) + (hasMarketOrderAcceptedMemberGroup() ? 2 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketOrderAcceptedPresenceBits=").append(marketOrderAcceptedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(orderId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", marketOrderAcceptedBitFields=").append(marketOrderAcceptedBitFields());
        builder.append(", symbolId=").append(symbolId());
        if (hasMarketOrderAcceptedSelfMatchScope()) {
            MarketOrderAcceptedSelfMatchScope marketOrderAcceptedSelfMatchScope = marketOrderAcceptedSelfMatchScope();
            if (marketOrderAcceptedSelfMatchScope == null) {
                builder.append(", marketOrderAcceptedSelfMatchScope=").append(marketOrderAcceptedSelfMatchScopeRaw());
            }
            else {
                builder.append(", marketOrderAcceptedSelfMatchScope=").append(marketOrderAcceptedSelfMatchScope.name());
            }
        }
        if (hasMarketOrderAcceptedSelfMatchInstruction()) {
            MarketOrderAcceptedSelfMatchInstruction marketOrderAcceptedSelfMatchInstruction = marketOrderAcceptedSelfMatchInstruction();
            if (marketOrderAcceptedSelfMatchInstruction == null) {
                builder.append(", marketOrderAcceptedSelfMatchInstruction=").append(marketOrderAcceptedSelfMatchInstructionRaw());
            }
            else {
                builder.append(", marketOrderAcceptedSelfMatchInstruction=").append(marketOrderAcceptedSelfMatchInstruction.name());
            }
        }
        if (hasMarketOrderAcceptedUserData()) {
            builder.append(", marketOrderAcceptedUserData=").append(marketOrderAcceptedUserData());
        }
        if (hasMarketOrderAcceptedMpid()) {
            builder.append(", marketOrderAcceptedMpid=").append(marketOrderAcceptedMpid());
        }
        if (hasMarketOrderAcceptedMemberGroup()) {
            builder.append(", marketOrderAcceptedMemberGroup=").append(marketOrderAcceptedMemberGroup());
        }
        if (hasMarketOrderAcceptedLocateBroker()) {
            builder.append(", marketOrderAcceptedLocateBroker=").append(marketOrderAcceptedLocateBroker());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
