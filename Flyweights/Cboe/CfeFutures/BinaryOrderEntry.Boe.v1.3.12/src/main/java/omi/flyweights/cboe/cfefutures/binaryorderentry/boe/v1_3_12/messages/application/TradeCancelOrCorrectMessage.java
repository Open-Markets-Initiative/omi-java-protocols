package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.Capacity;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.OpenClose;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums.Side;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.types.TextView;

/**
 * Represents the TradeCancelOrCorrectMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Trade Cancel or Correct Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelOrCorrectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Or Correct Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 84;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #execRefId()} starts, from the message's start.
     */
    public static final int EXEC_REF_ID_OFFSET = 36;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 44;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 45;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 46;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 50;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 54;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 58;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #correctedPrice()} starts, from the message's start.
     */
    public static final int CORRECTED_PRICE_OFFSET = 66;

    /**
     * The decimal places of {@link #correctedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_PRICE_DECIMALS = 4;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 74;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 83;

    /**
     * Where {@link #tradeCancelorCorrectReturnBitfield1()} starts, from the message's start.
     */
    public static final int TRADE_CANCELOR_CORRECT_RETURN_BITFIELD_1_OFFSET = 84;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelOrCorrectMessage() {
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
        if (hasTradeCancelorCorrectReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolLong()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCapacity()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMaturityDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOpenClose()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCorrectedSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCmtaNumber()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the CFE Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in CFE FIX. Unique ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe. A leading tilde (~) cannot be sent on any ClOrdId and will result in a reject. These are reserved for internal use by CFE and could be received as a result of a system-generated ClOrdId. If the ClOrdID matches a live order, the order will be rejected as duplicate. Sent to the OCC in the Order ID field. Note: CFE only enforces uniqueness of ClOrdID values among currently live orders, which includes long-lived GTC and GTD orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to OrderID (37) in CFE FIX. Order identifier supplied by CFE. This identifier corresponds to the identifiers used in CFE market data products. Sent to the OCC in the Exchange Data field.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Corresponds to ExecRefID (19) in CFE FIX. Refers to the ExecID of the fill being cancelled or corrected.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execRefId() {
        return Codec.getLongLE(buffer, offset + EXEC_REF_ID_OFFSET);
    }

    /**
     * Corresponds to Side (54) in CFE FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in CFE FIX. 1 = Buy 2 = Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Last Shares
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * For trade corrections, this is the new trade price. For trade breaks, this is set to 0.
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_PRICE_DECIMALS
     */
    public long correctedPrice() {
        return Codec.getLongLE(buffer, offset + CORRECTED_PRICE_OFFSET);
    }

    /**
     * Corresponds to OrigTime (42). The date and time of the original trade, in GMT.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long origTime() {
        return Codec.getLongLE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield1()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield1() {
        if (!hasTradeCancelorCorrectReturnBitfield1()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + TRADE_CANCELOR_CORRECT_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Trade Cancelor Correct Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectReturnBitfield1TradeCancelorCorrectReturnBitfield1Side() {
        return (tradeCancelorCorrectReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectReturnBitfield1TradeCancelorCorrectReturnBitfield1PegDifference() {
        return ((tradeCancelorCorrectReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectReturnBitfield1TradeCancelorCorrectReturnBitfield1Price() {
        return ((tradeCancelorCorrectReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectReturnBitfield1TradeCancelorCorrectReturnBitfield1ExecInst() {
        return ((tradeCancelorCorrectReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 1 Order Type
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectReturnBitfield1TradeCancelorCorrectReturnBitfield1OrderType() {
        return ((tradeCancelorCorrectReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectReturnBitfield1TradeCancelorCorrectReturnBitfield1TimeInForce() {
        return ((tradeCancelorCorrectReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectReturnBitfield1TradeCancelorCorrectReturnBitfield1MinQty() {
        return ((tradeCancelorCorrectReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectReturnBitfield1TradeCancelorCorrectReturnBitfield1MaxRemovePct() {
        return ((tradeCancelorCorrectReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield2()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield2() {
        if (!hasTradeCancelorCorrectReturnBitfield2()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield2());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2Symbol() {
        return (tradeCancelorCorrectReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2SymbolSfx() {
        return ((tradeCancelorCorrectReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2Currency() {
        return ((tradeCancelorCorrectReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2IdSource() {
        return ((tradeCancelorCorrectReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2SecurityId() {
        return ((tradeCancelorCorrectReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2SecurityExchange() {
        return ((tradeCancelorCorrectReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2Capacity() {
        return ((tradeCancelorCorrectReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 2 Reserved
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2Reserved() {
        return ((tradeCancelorCorrectReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield2() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield3()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield3() {
        if (!hasTradeCancelorCorrectReturnBitfield3()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield3());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectReturnBitfield3TradeCancelorCorrectReturnBitfield3Account() {
        return (tradeCancelorCorrectReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectReturnBitfield3TradeCancelorCorrectReturnBitfield3ClearingFirm() {
        return ((tradeCancelorCorrectReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectReturnBitfield3TradeCancelorCorrectReturnBitfield3ClearingAccount() {
        return ((tradeCancelorCorrectReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectReturnBitfield3TradeCancelorCorrectReturnBitfield3DisplayIndicator() {
        return ((tradeCancelorCorrectReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectReturnBitfield3TradeCancelorCorrectReturnBitfield3MaxFloor() {
        return ((tradeCancelorCorrectReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectReturnBitfield3TradeCancelorCorrectReturnBitfield3DiscretionAmount() {
        return ((tradeCancelorCorrectReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectReturnBitfield3TradeCancelorCorrectReturnBitfield3OrderQty() {
        return ((tradeCancelorCorrectReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectReturnBitfield3TradeCancelorCorrectReturnBitfield3PreventMatch() {
        return ((tradeCancelorCorrectReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield3() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield4()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield4() {
        if (!hasTradeCancelorCorrectReturnBitfield4()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield4());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4MaturityDate() {
        return (tradeCancelorCorrectReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4StrikePrice() {
        return ((tradeCancelorCorrectReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4PutOrCall() {
        return ((tradeCancelorCorrectReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4OpenClose() {
        return ((tradeCancelorCorrectReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4ClOrdIdBatch() {
        return ((tradeCancelorCorrectReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4CorrectedSize() {
        return ((tradeCancelorCorrectReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4PartyId() {
        return ((tradeCancelorCorrectReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4AccessFee() {
        return ((tradeCancelorCorrectReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield4() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield5()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield5() {
        if (!hasTradeCancelorCorrectReturnBitfield5()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield5());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectReturnBitfield5TradeCancelorCorrectReturnBitfield5OrigClOrdId() {
        return (tradeCancelorCorrectReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectReturnBitfield5TradeCancelorCorrectReturnBitfield5LeavesQty() {
        return ((tradeCancelorCorrectReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectReturnBitfield5TradeCancelorCorrectReturnBitfield5LastShares() {
        return ((tradeCancelorCorrectReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectReturnBitfield5TradeCancelorCorrectReturnBitfield5LastPx() {
        return ((tradeCancelorCorrectReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectReturnBitfield5TradeCancelorCorrectReturnBitfield5DisplayPrice() {
        return ((tradeCancelorCorrectReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectReturnBitfield5TradeCancelorCorrectReturnBitfield5WorkingPrice() {
        return ((tradeCancelorCorrectReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectReturnBitfield5TradeCancelorCorrectReturnBitfield5BaseLiquidityIndicator() {
        return ((tradeCancelorCorrectReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectReturnBitfield5TradeCancelorCorrectReturnBitfield5ExpireTime() {
        return ((tradeCancelorCorrectReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield5() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield6()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield6() {
        if (!hasTradeCancelorCorrectReturnBitfield6()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield6());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectReturnBitfield6TradeCancelorCorrectReturnBitfield6SecondaryOrderId() {
        return (tradeCancelorCorrectReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectReturnBitfield6TradeCancelorCorrectReturnBitfield6Ccp() {
        return ((tradeCancelorCorrectReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectReturnBitfield6TradeCancelorCorrectReturnBitfield6ContraCapacity() {
        return ((tradeCancelorCorrectReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 6 Attributed Order
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectReturnBitfield6TradeCancelorCorrectReturnBitfield6AttributedOrder() {
        return ((tradeCancelorCorrectReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectReturnBitfield6TradeCancelorCorrectReturnBitfield6ExtExecInst() {
        return ((tradeCancelorCorrectReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectReturnBitfield6TradeCancelorCorrectReturnBitfield6BulkOrderIds() {
        return ((tradeCancelorCorrectReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectReturnBitfield6TradeCancelorCorrectReturnBitfield6BulkRejectReasons() {
        return ((tradeCancelorCorrectReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectReturnBitfield6TradeCancelorCorrectReturnBitfield6PartyRole() {
        return ((tradeCancelorCorrectReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield6() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield7()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield7() {
        if (!hasTradeCancelorCorrectReturnBitfield7()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield7());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectReturnBitfield7TradeCancelorCorrectReturnBitfield7SubLiquidityIndicator() {
        return (tradeCancelorCorrectReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectReturnBitfield7TradeCancelorCorrectReturnBitfield7TradeReportTypeReturn() {
        return ((tradeCancelorCorrectReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectReturnBitfield7TradeCancelorCorrectReturnBitfield7TradePublishIndReturn() {
        return ((tradeCancelorCorrectReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectReturnBitfield7TradeCancelorCorrectReturnBitfield7Text() {
        return ((tradeCancelorCorrectReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectReturnBitfield7TradeCancelorCorrectReturnBitfield7Bid() {
        return ((tradeCancelorCorrectReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectReturnBitfield7TradeCancelorCorrectReturnBitfield7Offer() {
        return ((tradeCancelorCorrectReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectReturnBitfield7TradeCancelorCorrectReturnBitfield7LargeSize() {
        return ((tradeCancelorCorrectReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectReturnBitfield7TradeCancelorCorrectReturnBitfield7LastMkt() {
        return ((tradeCancelorCorrectReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield7() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield8()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield8() {
        if (!hasTradeCancelorCorrectReturnBitfield8()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield8());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectReturnBitfield8TradeCancelorCorrectReturnBitfield8FeeCode() {
        return (tradeCancelorCorrectReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectReturnBitfield8TradeCancelorCorrectReturnBitfield8EchoText() {
        return ((tradeCancelorCorrectReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectReturnBitfield8TradeCancelorCorrectReturnBitfield8StopPx() {
        return ((tradeCancelorCorrectReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectReturnBitfield8TradeCancelorCorrectReturnBitfield8RoutingInst() {
        return ((tradeCancelorCorrectReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectReturnBitfield8TradeCancelorCorrectReturnBitfield8RoutStrategy() {
        return ((tradeCancelorCorrectReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectReturnBitfield8TradeCancelorCorrectReturnBitfield8RouteDeliveryMethod() {
        return ((tradeCancelorCorrectReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectReturnBitfield8TradeCancelorCorrectReturnBitfield8ExDestination() {
        return ((tradeCancelorCorrectReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectReturnBitfield8TradeCancelorCorrectReturnBitfield8TradeReportRefId() {
        return ((tradeCancelorCorrectReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield8() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield9()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield9() {
        if (!hasTradeCancelorCorrectReturnBitfield9()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield9());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9MarketingFeeCode() {
        return (tradeCancelorCorrectReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9TargetPartyId() {
        return ((tradeCancelorCorrectReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9AuctionId() {
        return ((tradeCancelorCorrectReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9OrderCategory() {
        return ((tradeCancelorCorrectReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9LiquidityProvision() {
        return ((tradeCancelorCorrectReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9CmtaNumber() {
        return ((tradeCancelorCorrectReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9CrossType() {
        return ((tradeCancelorCorrectReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9CrossPrioritization() {
        return ((tradeCancelorCorrectReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield9() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield10()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield10() {
        if (!hasTradeCancelorCorrectReturnBitfield10()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield10());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectReturnBitfield10TradeCancelorCorrectReturnBitfield10CrossId() {
        return (tradeCancelorCorrectReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectReturnBitfield10TradeCancelorCorrectReturnBitfield10AllocQty() {
        return ((tradeCancelorCorrectReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectReturnBitfield10TradeCancelorCorrectReturnBitfield10GiveUpFirmId() {
        return ((tradeCancelorCorrectReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 10 Routing F Irm Id
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectReturnBitfield10TradeCancelorCorrectReturnBitfield10RoutingFIrmId() {
        return ((tradeCancelorCorrectReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectReturnBitfield10TradeCancelorCorrectReturnBitfield10WaiverType() {
        return ((tradeCancelorCorrectReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectReturnBitfield10TradeCancelorCorrectReturnBitfield10CrossExclusionIndicator() {
        return ((tradeCancelorCorrectReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectReturnBitfield10TradeCancelorCorrectReturnBitfield10PriceFormation() {
        return ((tradeCancelorCorrectReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectReturnBitfield10TradeCancelorCorrectReturnBitfield10ClientQualifiedRole() {
        return ((tradeCancelorCorrectReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield10() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield11()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield11() {
        if (!hasTradeCancelorCorrectReturnBitfield11()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield11());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectReturnBitfield11TradeCancelorCorrectReturnBitfield11ClientId() {
        return (tradeCancelorCorrectReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectReturnBitfield11TradeCancelorCorrectReturnBitfield11InvestorId() {
        return ((tradeCancelorCorrectReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectReturnBitfield11TradeCancelorCorrectReturnBitfield11ExecutorId() {
        return ((tradeCancelorCorrectReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectReturnBitfield11TradeCancelorCorrectReturnBitfield11OrderOrigination() {
        return ((tradeCancelorCorrectReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectReturnBitfield11TradeCancelorCorrectReturnBitfield11Algo() {
        return ((tradeCancelorCorrectReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectReturnBitfield11TradeCancelorCorrectReturnBitfield11DeferralReason() {
        return ((tradeCancelorCorrectReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectReturnBitfield11TradeCancelorCorrectReturnBitfield11InvestorQualifiedRole() {
        return ((tradeCancelorCorrectReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectReturnBitfield11TradeCancelorCorrectReturnBitfield11ExecutorQualifiedRole() {
        return ((tradeCancelorCorrectReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield11() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield12()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield12() {
        if (!hasTradeCancelorCorrectReturnBitfield12()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield12());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectReturnBitfield12TradeCancelorCorrectReturnBitfield12CtiCode() {
        return (tradeCancelorCorrectReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectReturnBitfield12TradeCancelorCorrectReturnBitfield12ManualOrderIndicator() {
        return ((tradeCancelorCorrectReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 12 Oeoid
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectReturnBitfield12TradeCancelorCorrectReturnBitfield12Oeoid() {
        return ((tradeCancelorCorrectReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectReturnBitfield12TradeCancelorCorrectReturnBitfield12TradeDate() {
        return ((tradeCancelorCorrectReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectReturnBitfield12TradeCancelorCorrectReturnBitfield12ClearingPrice() {
        return ((tradeCancelorCorrectReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectReturnBitfield12TradeCancelorCorrectReturnBitfield12ClearingSize() {
        return ((tradeCancelorCorrectReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectReturnBitfield12TradeCancelorCorrectReturnBitfield12ClearingSymbol() {
        return ((tradeCancelorCorrectReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 12 Reserved
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectReturnBitfield12TradeCancelorCorrectReturnBitfield12Reserved() {
        return ((tradeCancelorCorrectReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield12() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield13()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield13() {
        if (!hasTradeCancelorCorrectReturnBitfield13()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield13());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectReturnBitfield13TradeCancelorCorrectReturnBitfield13CumQty() {
        return (tradeCancelorCorrectReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectReturnBitfield13TradeCancelorCorrectReturnBitfield13DayOrderQty() {
        return ((tradeCancelorCorrectReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectReturnBitfield13TradeCancelorCorrectReturnBitfield13DayCumQty() {
        return ((tradeCancelorCorrectReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectReturnBitfield13TradeCancelorCorrectReturnBitfield13AvgPx() {
        return ((tradeCancelorCorrectReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectReturnBitfield13TradeCancelorCorrectReturnBitfield13DayAvgPx() {
        return ((tradeCancelorCorrectReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectReturnBitfield13TradeCancelorCorrectReturnBitfield13PendingStatus() {
        return ((tradeCancelorCorrectReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectReturnBitfield13TradeCancelorCorrectReturnBitfield13DrillThruProtection() {
        return ((tradeCancelorCorrectReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectReturnBitfield13TradeCancelorCorrectReturnBitfield13MultilegReportingType() {
        return ((tradeCancelorCorrectReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield13() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield14()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield14() {
        if (!hasTradeCancelorCorrectReturnBitfield14()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield14());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectReturnBitfield14TradeCancelorCorrectReturnBitfield14LegCfiCode() {
        return (tradeCancelorCorrectReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectReturnBitfield14TradeCancelorCorrectReturnBitfield14LegMaturityDate() {
        return ((tradeCancelorCorrectReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectReturnBitfield14TradeCancelorCorrectReturnBitfield14LegStrikePrice() {
        return ((tradeCancelorCorrectReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectReturnBitfield14TradeCancelorCorrectReturnBitfield14RoomId() {
        return ((tradeCancelorCorrectReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectReturnBitfield14TradeCancelorCorrectReturnBitfield14SecondaryExecId() {
        return ((tradeCancelorCorrectReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectReturnBitfield14TradeCancelorCorrectReturnBitfield14UserRequestId() {
        return ((tradeCancelorCorrectReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectReturnBitfield14TradeCancelorCorrectReturnBitfield14SisUsername() {
        return ((tradeCancelorCorrectReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectReturnBitfield14TradeCancelorCorrectReturnBitfield14UserStatus() {
        return ((tradeCancelorCorrectReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield14() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield15()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield15() {
        if (!hasTradeCancelorCorrectReturnBitfield15()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield15());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectReturnBitfield15TradeCancelorCorrectReturnBitfield15TradeReportingIndicator() {
        return (tradeCancelorCorrectReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectReturnBitfield15TradeCancelorCorrectReturnBitfield15EquityPartyId() {
        return ((tradeCancelorCorrectReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectReturnBitfield15TradeCancelorCorrectReturnBitfield15EquityNbboProtect() {
        return ((tradeCancelorCorrectReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectReturnBitfield15TradeCancelorCorrectReturnBitfield15MassCancelId() {
        return ((tradeCancelorCorrectReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectReturnBitfield15TradeCancelorCorrectReturnBitfield15TradePublishInd() {
        return ((tradeCancelorCorrectReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectReturnBitfield15TradeCancelorCorrectReturnBitfield15ReportTime() {
        return ((tradeCancelorCorrectReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectReturnBitfield15TradeCancelorCorrectReturnBitfield15LegSymbolSfx() {
        return ((tradeCancelorCorrectReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectReturnBitfield15TradeCancelorCorrectReturnBitfield15ClientIdAttr() {
        return ((tradeCancelorCorrectReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield15() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield16()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield16() {
        if (!hasTradeCancelorCorrectReturnBitfield16()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield16());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectReturnBitfield16TradeCancelorCorrectReturnBitfield16FrequentTraderId() {
        return (tradeCancelorCorrectReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectReturnBitfield16TradeCancelorCorrectReturnBitfield16SessionEligibility() {
        return ((tradeCancelorCorrectReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectReturnBitfield16TradeCancelorCorrectReturnBitfield16ComboOrder() {
        return ((tradeCancelorCorrectReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectReturnBitfield16TradeCancelorCorrectReturnBitfield16Compression() {
        return ((tradeCancelorCorrectReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectReturnBitfield16TradeCancelorCorrectReturnBitfield16FloorDestination() {
        return ((tradeCancelorCorrectReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectReturnBitfield16TradeCancelorCorrectReturnBitfield16FloorRoutingInst() {
        return ((tradeCancelorCorrectReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectReturnBitfield16TradeCancelorCorrectReturnBitfield16MultiClassSprd() {
        return ((tradeCancelorCorrectReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectReturnBitfield16TradeCancelorCorrectReturnBitfield16OrderOrigin() {
        return ((tradeCancelorCorrectReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield16() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield17()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield17() {
        if (!hasTradeCancelorCorrectReturnBitfield17()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield17());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectReturnBitfield17TradeCancelorCorrectReturnBitfield17PriceType() {
        return (tradeCancelorCorrectReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectReturnBitfield17TradeCancelorCorrectReturnBitfield17StrategyId() {
        return ((tradeCancelorCorrectReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectReturnBitfield17TradeCancelorCorrectReturnBitfield17TradingSessionId() {
        return ((tradeCancelorCorrectReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectReturnBitfield17TradeCancelorCorrectReturnBitfield17TradeThroughAlertType() {
        return ((tradeCancelorCorrectReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectReturnBitfield17TradeCancelorCorrectReturnBitfield17SenderLocationId() {
        return ((tradeCancelorCorrectReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectReturnBitfield17TradeCancelorCorrectReturnBitfield17FloorTraderAcronym() {
        return ((tradeCancelorCorrectReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectReturnBitfield17TradeCancelorCorrectReturnBitfield17ExecLegCfiCode() {
        return ((tradeCancelorCorrectReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectReturnBitfield17TradeCancelorCorrectReturnBitfield17CustOrderHandlingInst() {
        return ((tradeCancelorCorrectReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield17() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet TradeCancelorCorrect byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectReturnBitfield18()} says it is not on the wire
     */
    public byte tradeCancelorCorrectReturnBitfield18() {
        if (!hasTradeCancelorCorrectReturnBitfield18()) {
            throw new IllegalStateException("Trade Cancelor Correct Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectReturnBitfield18());
    }

    /**
     * Trade Cancelor Correct Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #tradeCancelorCorrectReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectReturnBitfield18TradeCancelorCorrectReturnBitfield18Reserved1() {
        return (tradeCancelorCorrectReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #tradeCancelorCorrectReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectReturnBitfield18TradeCancelorCorrectReturnBitfield18CrossInitiator() {
        return ((tradeCancelorCorrectReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #tradeCancelorCorrectReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectReturnBitfield18TradeCancelorCorrectReturnBitfield18Subreason() {
        return ((tradeCancelorCorrectReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 18 Reserved 8
     *
     * @return bit 3 of {@link #tradeCancelorCorrectReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectReturnBitfield18TradeCancelorCorrectReturnBitfield18Reserved8() {
        return ((tradeCancelorCorrectReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #tradeCancelorCorrectReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectReturnBitfield18TradeCancelorCorrectReturnBitfield18Reserved16() {
        return ((tradeCancelorCorrectReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 18 Reserved 32
     *
     * @return bit 5 of {@link #tradeCancelorCorrectReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectReturnBitfield18TradeCancelorCorrectReturnBitfield18Reserved32() {
        return ((tradeCancelorCorrectReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 18 Reserved 64
     *
     * @return bit 6 of {@link #tradeCancelorCorrectReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectReturnBitfield18TradeCancelorCorrectReturnBitfield18Reserved64() {
        return ((tradeCancelorCorrectReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #tradeCancelorCorrectReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectReturnBitfield18TradeCancelorCorrectReturnBitfield18Reserved128() {
        return ((tradeCancelorCorrectReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectReturnBitfield18() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasTradeCancelorCorrectReturnBitfield2() && tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2Symbol());
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public TextView symbolLong() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return symbolLongView.wrap(buffer, offset + offsetOfSymbolLong());
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public long symbolLongRaw() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolLong());
    }

    private int offsetOfSymbolLong() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasTradeCancelorCorrectReturnBitfield2() && tradeCancelorCorrectReturnBitfield2TradeCancelorCorrectReturnBitfield2Capacity());
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public char capacityRaw() {
        if (!hasCapacity()) {
            throw new IllegalStateException("Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCapacity()) & 0xFF);
    }

    private int offsetOfCapacity() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield18() ? 1 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasTradeCancelorCorrectReturnBitfield4() && tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4MaturityDate());
    }

    /**
     * Maturity Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaturityDate()} says it is not on the wire
     */
    public long maturityDate() {
        if (!hasMaturityDate()) {
            throw new IllegalStateException("Maturity Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaturityDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaturityDate() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield18() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasTradeCancelorCorrectReturnBitfield4() && tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4OpenClose());
    }

    /**
     * Open Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open Close
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public char openCloseRaw() {
        if (!hasOpenClose()) {
            throw new IllegalStateException("Open Close is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOpenClose()) & 0xFF);
    }

    private int offsetOfOpenClose() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield18() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #correctedSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCorrectedSize() {
        return (numberOfReturnBitfields() >= 4L) && (hasTradeCancelorCorrectReturnBitfield4() && tradeCancelorCorrectReturnBitfield4TradeCancelorCorrectReturnBitfield4CorrectedSize());
    }

    /**
     * Corrected Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCorrectedSize()} says it is not on the wire
     */
    public long correctedSize() {
        if (!hasCorrectedSize()) {
            throw new IllegalStateException("Corrected Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCorrectedSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfCorrectedSize() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield18() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasTradeCancelorCorrectReturnBitfield9() && tradeCancelorCorrectReturnBitfield9TradeCancelorCorrectReturnBitfield9CmtaNumber());
    }

    /**
     * Cmta Number
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCmtaNumber()} says it is not on the wire
     */
    public long cmtaNumber() {
        if (!hasCmtaNumber()) {
            throw new IllegalStateException("Cmta Number is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCmtaNumber()) & 0xFFFFFFFFL;
    }

    private int offsetOfCmtaNumber() {
        return 84 + (hasTradeCancelorCorrectReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectReturnBitfield18() ? 1 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasMaturityDate() ? 4 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", execRefId=").append(Long.toUnsignedString(execRefId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", correctedPrice=").append(correctedPrice());
        builder.append(", origTime=").append(origTime());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasTradeCancelorCorrectReturnBitfield1()) {
            builder.append(", tradeCancelorCorrectReturnBitfield1=").append(tradeCancelorCorrectReturnBitfield1());
        }
        if (hasTradeCancelorCorrectReturnBitfield2()) {
            builder.append(", tradeCancelorCorrectReturnBitfield2=").append(tradeCancelorCorrectReturnBitfield2());
        }
        if (hasTradeCancelorCorrectReturnBitfield3()) {
            builder.append(", tradeCancelorCorrectReturnBitfield3=").append(tradeCancelorCorrectReturnBitfield3());
        }
        if (hasTradeCancelorCorrectReturnBitfield4()) {
            builder.append(", tradeCancelorCorrectReturnBitfield4=").append(tradeCancelorCorrectReturnBitfield4());
        }
        if (hasTradeCancelorCorrectReturnBitfield5()) {
            builder.append(", tradeCancelorCorrectReturnBitfield5=").append(tradeCancelorCorrectReturnBitfield5());
        }
        if (hasTradeCancelorCorrectReturnBitfield6()) {
            builder.append(", tradeCancelorCorrectReturnBitfield6=").append(tradeCancelorCorrectReturnBitfield6());
        }
        if (hasTradeCancelorCorrectReturnBitfield7()) {
            builder.append(", tradeCancelorCorrectReturnBitfield7=").append(tradeCancelorCorrectReturnBitfield7());
        }
        if (hasTradeCancelorCorrectReturnBitfield8()) {
            builder.append(", tradeCancelorCorrectReturnBitfield8=").append(tradeCancelorCorrectReturnBitfield8());
        }
        if (hasTradeCancelorCorrectReturnBitfield9()) {
            builder.append(", tradeCancelorCorrectReturnBitfield9=").append(tradeCancelorCorrectReturnBitfield9());
        }
        if (hasTradeCancelorCorrectReturnBitfield10()) {
            builder.append(", tradeCancelorCorrectReturnBitfield10=").append(tradeCancelorCorrectReturnBitfield10());
        }
        if (hasTradeCancelorCorrectReturnBitfield11()) {
            builder.append(", tradeCancelorCorrectReturnBitfield11=").append(tradeCancelorCorrectReturnBitfield11());
        }
        if (hasTradeCancelorCorrectReturnBitfield12()) {
            builder.append(", tradeCancelorCorrectReturnBitfield12=").append(tradeCancelorCorrectReturnBitfield12());
        }
        if (hasTradeCancelorCorrectReturnBitfield13()) {
            builder.append(", tradeCancelorCorrectReturnBitfield13=").append(tradeCancelorCorrectReturnBitfield13());
        }
        if (hasTradeCancelorCorrectReturnBitfield14()) {
            builder.append(", tradeCancelorCorrectReturnBitfield14=").append(tradeCancelorCorrectReturnBitfield14());
        }
        if (hasTradeCancelorCorrectReturnBitfield15()) {
            builder.append(", tradeCancelorCorrectReturnBitfield15=").append(tradeCancelorCorrectReturnBitfield15());
        }
        if (hasTradeCancelorCorrectReturnBitfield16()) {
            builder.append(", tradeCancelorCorrectReturnBitfield16=").append(tradeCancelorCorrectReturnBitfield16());
        }
        if (hasTradeCancelorCorrectReturnBitfield17()) {
            builder.append(", tradeCancelorCorrectReturnBitfield17=").append(tradeCancelorCorrectReturnBitfield17());
        }
        if (hasTradeCancelorCorrectReturnBitfield18()) {
            builder.append(", tradeCancelorCorrectReturnBitfield18=").append(tradeCancelorCorrectReturnBitfield18());
        }
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasCapacity()) {
            Capacity capacity = capacity();
            if (capacity == null) {
                builder.append(", capacity=").append(capacityRaw());
            }
            else {
                builder.append(", capacity=").append(capacity.name());
            }
        }
        if (hasMaturityDate()) {
            builder.append(", maturityDate=").append(maturityDate());
        }
        if (hasOpenClose()) {
            OpenClose openClose = openClose();
            if (openClose == null) {
                builder.append(", openClose=").append(openCloseRaw());
            }
            else {
                builder.append(", openClose=").append(openClose.name());
            }
        }
        if (hasCorrectedSize()) {
            builder.append(", correctedSize=").append(correctedSize());
        }
        if (hasCmtaNumber()) {
            builder.append(", cmtaNumber=").append(cmtaNumber());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
