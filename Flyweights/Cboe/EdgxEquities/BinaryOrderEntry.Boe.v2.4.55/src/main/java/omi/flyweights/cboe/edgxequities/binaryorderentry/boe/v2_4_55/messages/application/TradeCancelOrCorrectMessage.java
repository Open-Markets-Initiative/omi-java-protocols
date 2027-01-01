package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.messages.application;

import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.enums.Capacity;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.enums.Side;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.Codec;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.Flyweight;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.Message;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.TextView;

/**
 * Represents the TradeCancelOrCorrectMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Used to relay a trade which has been cancelled (busted) or corrected (price change only). The CorrectedPrice field will be set to 0 for cancelled trades and to the new trade price for corrected trades. Trade Cancel or Correct messages can be sent for same day as well as previous day trades.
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
     * Where {@link #returnBitfield1()} starts, from the message's start.
     */
    public static final int RETURN_BITFIELD_1_OFFSET = 84;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(8, (byte) '\u0000', false, true);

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
        if (hasReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbol()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbolSfx()) {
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
        if (hasSubLiquidityIndicator()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the Cboe Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, pipe, the at symbol and double quotes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to OrderID (37) in Cboe FIX. Order identifier supplied by Cboe.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Corresponds to ExecRefID (19) in Cboe FIX. Refers to the ExecID of the fill being cancelled or corrected.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execRefId() {
        return Codec.getLongLE(buffer, offset + EXEC_REF_ID_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the trade added or removed liquidity.
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Indicates whether the trade added or removed liquidity.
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
     * Corresponds to LastShares (32) in Cboe FIX. Executed share quantity.
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corresponds to LastPx (31) in Cboe FIX. Price of this fill.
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
     * Number of bitfields to follow.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #returnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderAcknowledgment byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield1()} says it is not on the wire
     */
    public byte returnBitfield1() {
        if (!hasReturnBitfield1()) {
            throw new IllegalStateException("Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Side() {
        return (returnBitfield1() & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1PegDifference() {
        return ((returnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Price() {
        return ((returnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1ExecInst() {
        return ((returnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1OrdType() {
        return ((returnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1TimeInForce() {
        return ((returnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1MinQty() {
        return ((returnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #returnBitfield1()}
     */
    public boolean returnBitfield1ReturnBitfield1Reserved() {
        return ((returnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #returnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderAcknowledgment byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield2()} says it is not on the wire
     */
    public byte returnBitfield2() {
        if (!hasReturnBitfield2()) {
            throw new IllegalStateException("Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield2());
    }

    /**
     * Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Symbol() {
        return (returnBitfield2() & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2SymbolSfx() {
        return ((returnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Currency() {
        return ((returnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2IdSource() {
        return ((returnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2SecurityId() {
        return ((returnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2SecurityExchange() {
        return ((returnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2Capacity() {
        return ((returnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #returnBitfield2()}
     */
    public boolean returnBitfield2ReturnBitfield2ContraTrader() {
        return ((returnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield2() {
        return 84 + (hasReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderAcknowledgment byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield3()} says it is not on the wire
     */
    public byte returnBitfield3() {
        if (!hasReturnBitfield3()) {
            throw new IllegalStateException("Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield3());
    }

    /**
     * Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3Account() {
        return (returnBitfield3() & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3ClearingFirm() {
        return ((returnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3ClearingAccount() {
        return ((returnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3DisplayIndicator() {
        return ((returnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3MaxFloor() {
        return ((returnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3DiscretionAmount() {
        return ((returnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3OrderQty() {
        return ((returnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #returnBitfield3()}
     */
    public boolean returnBitfield3ReturnBitfield3PreventMatch() {
        return ((returnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield3() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderAcknowledgment byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield4()} says it is not on the wire
     */
    public byte returnBitfield4() {
        if (!hasReturnBitfield4()) {
            throw new IllegalStateException("Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield4());
    }

    /**
     * Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4MaturityDate() {
        return (returnBitfield4() & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4StrikePrice() {
        return ((returnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4PutOrCall() {
        return ((returnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4OpenClose() {
        return ((returnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4ClOrdIdBatch() {
        return ((returnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4CorrectedSize() {
        return ((returnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4PartyId() {
        return ((returnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #returnBitfield4()}
     */
    public boolean returnBitfield4ReturnBitfield4AccessFee() {
        return ((returnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield4() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderAcknowledgment byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield5()} says it is not on the wire
     */
    public byte returnBitfield5() {
        if (!hasReturnBitfield5()) {
            throw new IllegalStateException("Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield5());
    }

    /**
     * Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5OrigClOrdId() {
        return (returnBitfield5() & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LeavesQty() {
        return ((returnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LastShares() {
        return ((returnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5LastPx() {
        return ((returnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5DisplayPrice() {
        return ((returnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5WorkingPrice() {
        return ((returnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5BaseLiquidityIndicator() {
        return ((returnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #returnBitfield5()}
     */
    public boolean returnBitfield5ReturnBitfield5ExpireTime() {
        return ((returnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield5() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderAcknowledgment byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield6()} says it is not on the wire
     */
    public byte returnBitfield6() {
        if (!hasReturnBitfield6()) {
            throw new IllegalStateException("Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield6());
    }

    /**
     * Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6SecondaryOrderId() {
        return (returnBitfield6() & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6Ccp() {
        return ((returnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6ContraCapacity() {
        return ((returnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6AttributedQuote() {
        return ((returnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6ExtExecInst() {
        return ((returnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6BulkOrderIds() {
        return ((returnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6BulkRejectReasons() {
        return ((returnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #returnBitfield6()}
     */
    public boolean returnBitfield6ReturnBitfield6PartyRole() {
        return ((returnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield6() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderAcknowledgment byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield7()} says it is not on the wire
     */
    public byte returnBitfield7() {
        if (!hasReturnBitfield7()) {
            throw new IllegalStateException("Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield7());
    }

    /**
     * Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7SubLiquidityIndicator() {
        return (returnBitfield7() & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7TradeReportTypeReturn() {
        return ((returnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7TradePublishIndReturn() {
        return ((returnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Text() {
        return ((returnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Bid() {
        return ((returnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7Offer() {
        return ((returnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7LargeSize() {
        return ((returnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #returnBitfield7()}
     */
    public boolean returnBitfield7ReturnBitfield7LastMkt() {
        return ((returnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield7() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderAcknowledgment byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield8()} says it is not on the wire
     */
    public byte returnBitfield8() {
        if (!hasReturnBitfield8()) {
            throw new IllegalStateException("Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield8());
    }

    /**
     * Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8FeeCode() {
        return (returnBitfield8() & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8EchoText() {
        return ((returnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8StopPx() {
        return ((returnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8RoutingInst() {
        return ((returnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8RoutStrategy() {
        return ((returnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8RouteDeliveryMethod() {
        return ((returnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8ExDestination() {
        return ((returnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #returnBitfield8()}
     */
    public boolean returnBitfield8ReturnBitfield8TradeReportRefId() {
        return ((returnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield8() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderAcknowledgment byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield9()} says it is not on the wire
     */
    public byte returnBitfield9() {
        if (!hasReturnBitfield9()) {
            throw new IllegalStateException("Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield9());
    }

    /**
     * Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9MarketingFeeCode() {
        return (returnBitfield9() & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9TargetPartyId() {
        return ((returnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9AuctionId() {
        return ((returnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9OrderCategory() {
        return ((returnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9LiquidityProvision() {
        return ((returnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9CmtaNumber() {
        return ((returnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9CrossType() {
        return ((returnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #returnBitfield9()}
     */
    public boolean returnBitfield9ReturnBitfield9CrossPrioritization() {
        return ((returnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield9() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderAcknowledgment byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield10()} says it is not on the wire
     */
    public byte returnBitfield10() {
        if (!hasReturnBitfield10()) {
            throw new IllegalStateException("Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield10());
    }

    /**
     * Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10CrossId() {
        return (returnBitfield10() & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10AllocQty() {
        return ((returnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10GiveUpFirmId() {
        return ((returnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10RoutingFirmId() {
        return ((returnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10WaiverType() {
        return ((returnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10CrossExclusionIndicator() {
        return ((returnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10PriceFormation() {
        return ((returnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #returnBitfield10()}
     */
    public boolean returnBitfield10ReturnBitfield10ClientQualifiedRole() {
        return ((returnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield10() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderAcknowledgment byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield11()} says it is not on the wire
     */
    public byte returnBitfield11() {
        if (!hasReturnBitfield11()) {
            throw new IllegalStateException("Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield11());
    }

    /**
     * Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11ClientId() {
        return (returnBitfield11() & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11InvestorId() {
        return ((returnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11ExecutorId() {
        return ((returnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11OrderOrigination() {
        return ((returnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11Algo() {
        return ((returnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11DeferralReason() {
        return ((returnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11InvestorQualifiedRole() {
        return ((returnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #returnBitfield11()}
     */
    public boolean returnBitfield11ReturnBitfield11ExecutorQualifiedRole() {
        return ((returnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield11() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderAcknowledgment byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield12()} says it is not on the wire
     */
    public byte returnBitfield12() {
        if (!hasReturnBitfield12()) {
            throw new IllegalStateException("Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield12());
    }

    /**
     * Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12CtiCode() {
        return (returnBitfield12() & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ManualOrderIndicator() {
        return ((returnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12OperatorId() {
        return ((returnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12TradeDate() {
        return ((returnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ClearingPrice() {
        return ((returnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ClearingSize() {
        return ((returnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ClearingSymbol() {
        return ((returnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #returnBitfield12()}
     */
    public boolean returnBitfield12ReturnBitfield12ClearingOptionalData() {
        return ((returnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield12() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderAcknowledgment byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield13()} says it is not on the wire
     */
    public byte returnBitfield13() {
        if (!hasReturnBitfield13()) {
            throw new IllegalStateException("Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield13());
    }

    /**
     * Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13CumQty() {
        return (returnBitfield13() & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayOrderQty() {
        return ((returnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayCumQty() {
        return ((returnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13AvgPx() {
        return ((returnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DayAvgPx() {
        return ((returnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13PendingStatus() {
        return ((returnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13DrillThruProtection() {
        return ((returnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #returnBitfield13()}
     */
    public boolean returnBitfield13ReturnBitfield13MultilegReportingType() {
        return ((returnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield13() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderAcknowledgment byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield14()} says it is not on the wire
     */
    public byte returnBitfield14() {
        if (!hasReturnBitfield14()) {
            throw new IllegalStateException("Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield14());
    }

    /**
     * Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14LegCfiCode() {
        return (returnBitfield14() & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14LegMaturityDate() {
        return ((returnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14LegStrikePrice() {
        return ((returnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14RoomId() {
        return ((returnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14SecondaryExecId() {
        return ((returnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14UserRequestId() {
        return ((returnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14SisUsername() {
        return ((returnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #returnBitfield14()}
     */
    public boolean returnBitfield14ReturnBitfield14UserStatus() {
        return ((returnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield14() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderAcknowledgment byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield15()} says it is not on the wire
     */
    public byte returnBitfield15() {
        if (!hasReturnBitfield15()) {
            throw new IllegalStateException("Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield15());
    }

    /**
     * Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15TradeReportingIndicator() {
        return (returnBitfield15() & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15EquityPartyId() {
        return ((returnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15EquityNbboProtect() {
        return ((returnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15MassCancelId() {
        return ((returnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15TradePublishInd() {
        return ((returnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15ReportTime() {
        return ((returnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15LegSymbolSfx() {
        return ((returnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #returnBitfield15()}
     */
    public boolean returnBitfield15ReturnBitfield15ClientIdAttr() {
        return ((returnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield15() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderAcknowledgment byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield16()} says it is not on the wire
     */
    public byte returnBitfield16() {
        if (!hasReturnBitfield16()) {
            throw new IllegalStateException("Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield16());
    }

    /**
     * Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16FrequentTraderId() {
        return (returnBitfield16() & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16SessionEligibility() {
        return ((returnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16ComboOrder() {
        return ((returnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16Compression() {
        return ((returnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16FloorDestination() {
        return ((returnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16FloorRoutingInst() {
        return ((returnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16MultiClassSprd() {
        return ((returnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #returnBitfield16()}
     */
    public boolean returnBitfield16ReturnBitfield16OrderOrigin() {
        return ((returnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield16() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderAcknowledgment byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield17()} says it is not on the wire
     */
    public byte returnBitfield17() {
        if (!hasReturnBitfield17()) {
            throw new IllegalStateException("Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield17());
    }

    /**
     * Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17PriceType() {
        return (returnBitfield17() & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17StrategyId() {
        return ((returnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17TradingSessionId() {
        return ((returnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17TradeThroughAlertType() {
        return ((returnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17SenderLocationId() {
        return ((returnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17FloorTraderAcronym() {
        return ((returnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17ExecLegCfiCode() {
        return ((returnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #returnBitfield17()}
     */
    public boolean returnBitfield17ReturnBitfield17CustOrderHandlingInst() {
        return ((returnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield17() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderAcknowledgment byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield18()} says it is not on the wire
     */
    public byte returnBitfield18() {
        if (!hasReturnBitfield18()) {
            throw new IllegalStateException("Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield18());
    }

    /**
     * Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #returnBitfield18()}
     */
    public boolean returnBitfield18ReturnBitfield18Reserved1() {
        return (returnBitfield18() & 1L) != 0L;
    }

    /**
     * Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #returnBitfield18()}
     */
    public boolean returnBitfield18ReturnBitfield18CrossInitiator() {
        return ((returnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #returnBitfield18()}
     */
    public boolean returnBitfield18ReturnBitfield18Subreason() {
        return ((returnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #returnBitfield18()}
     */
    public boolean returnBitfield18ReturnBitfield18CrossTradeFlag() {
        return ((returnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #returnBitfield18()}
     */
    public boolean returnBitfield18ReturnBitfield18Reserved16() {
        return ((returnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #returnBitfield18()}
     */
    public boolean returnBitfield18ReturnBitfield18Held() {
        return ((returnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #returnBitfield18()}
     */
    public boolean returnBitfield18ReturnBitfield18LocateBroker() {
        return ((returnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #returnBitfield18()}
     */
    public boolean returnBitfield18ReturnBitfield18Reserved128() {
        return ((returnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield18() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #returnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderAcknowledgment byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasReturnBitfield19()} says it is not on the wire
     */
    public byte returnBitfield19() {
        if (!hasReturnBitfield19()) {
            throw new IllegalStateException("Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfReturnBitfield19());
    }

    /**
     * Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #returnBitfield19()}
     */
    public boolean returnBitfield19ReturnBitfield19FloorTradeTime() {
        return (returnBitfield19() & 1L) != 0L;
    }

    /**
     * Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #returnBitfield19()}
     */
    public boolean returnBitfield19ReturnBitfield19EquityExDestination() {
        return ((returnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #returnBitfield19()}
     */
    public boolean returnBitfield19ReturnBitfield19CrossOnBehalfOfId() {
        return ((returnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #returnBitfield19()}
     */
    public boolean returnBitfield19ReturnBitfield19CmcSessions() {
        return ((returnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #returnBitfield19()}
     */
    public boolean returnBitfield19ReturnBitfield19IntraFirmTradeInd() {
        return ((returnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #returnBitfield19()}
     */
    public boolean returnBitfield19ReturnBitfield19CmcMatchQty() {
        return ((returnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Return Bitfield 19 Step Up Amount
     *
     * @return bit 6 of {@link #returnBitfield19()}
     */
    public boolean returnBitfield19ReturnBitfield19StepUpAmount() {
        return ((returnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #returnBitfield19()}
     */
    public boolean returnBitfield19ReturnBitfield19Reserved() {
        return ((returnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfReturnBitfield19() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbol() {
        return (numberOfReturnBitfields() >= 2L) && (hasReturnBitfield2() && returnBitfield2ReturnBitfield2Symbol());
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public TextView symbol() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return symbolView.wrap(buffer, offset + offsetOfSymbol());
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public long symbolRaw() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbol());
    }

    private int offsetOfSymbol() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasReturnBitfield18() ? 1 : 0) + (hasReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolSfx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolSfx() {
        return (numberOfReturnBitfields() >= 2L) && (hasReturnBitfield2() && returnBitfield2ReturnBitfield2SymbolSfx());
    }

    /**
     * Symbol Sfx
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolSfx()} says it is not on the wire
     */
    public TextView symbolSfx() {
        if (!hasSymbolSfx()) {
            throw new IllegalStateException("Symbol Sfx is not on the wire");
        }
        return symbolSfxView.wrap(buffer, offset + offsetOfSymbolSfx());
    }

    /**
     * Symbol Sfx
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolSfx()} says it is not on the wire
     */
    public long symbolSfxRaw() {
        if (!hasSymbolSfx()) {
            throw new IllegalStateException("Symbol Sfx is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolSfx());
    }

    private int offsetOfSymbolSfx() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasReturnBitfield18() ? 1 : 0) + (hasReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasReturnBitfield2() && returnBitfield2ReturnBitfield2Capacity());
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
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasReturnBitfield18() ? 1 : 0) + (hasReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #subLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSubLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 7L) && (hasReturnBitfield7() && returnBitfield7ReturnBitfield7SubLiquidityIndicator());
    }

    /**
     * Cboe may add additional values without notice. Members must gracefully ignore unknown values.
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasSubLiquidityIndicator()} says it is not on the wire
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Cboe may add additional values without notice. Members must gracefully ignore unknown values.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSubLiquidityIndicator()} says it is not on the wire
     */
    public char subLiquidityIndicatorRaw() {
        if (!hasSubLiquidityIndicator()) {
            throw new IllegalStateException("Sub Liquidity Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSubLiquidityIndicator()) & 0xFF);
    }

    private int offsetOfSubLiquidityIndicator() {
        return 84 + (hasReturnBitfield1() ? 1 : 0) + (hasReturnBitfield2() ? 1 : 0) + (hasReturnBitfield3() ? 1 : 0) + (hasReturnBitfield4() ? 1 : 0) + (hasReturnBitfield5() ? 1 : 0) + (hasReturnBitfield6() ? 1 : 0) + (hasReturnBitfield7() ? 1 : 0) + (hasReturnBitfield8() ? 1 : 0) + (hasReturnBitfield9() ? 1 : 0) + (hasReturnBitfield10() ? 1 : 0) + (hasReturnBitfield11() ? 1 : 0) + (hasReturnBitfield12() ? 1 : 0) + (hasReturnBitfield13() ? 1 : 0) + (hasReturnBitfield14() ? 1 : 0) + (hasReturnBitfield15() ? 1 : 0) + (hasReturnBitfield16() ? 1 : 0) + (hasReturnBitfield17() ? 1 : 0) + (hasReturnBitfield18() ? 1 : 0) + (hasReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0);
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
        if (hasReturnBitfield1()) {
            builder.append(", returnBitfield1=").append(returnBitfield1());
        }
        if (hasReturnBitfield2()) {
            builder.append(", returnBitfield2=").append(returnBitfield2());
        }
        if (hasReturnBitfield3()) {
            builder.append(", returnBitfield3=").append(returnBitfield3());
        }
        if (hasReturnBitfield4()) {
            builder.append(", returnBitfield4=").append(returnBitfield4());
        }
        if (hasReturnBitfield5()) {
            builder.append(", returnBitfield5=").append(returnBitfield5());
        }
        if (hasReturnBitfield6()) {
            builder.append(", returnBitfield6=").append(returnBitfield6());
        }
        if (hasReturnBitfield7()) {
            builder.append(", returnBitfield7=").append(returnBitfield7());
        }
        if (hasReturnBitfield8()) {
            builder.append(", returnBitfield8=").append(returnBitfield8());
        }
        if (hasReturnBitfield9()) {
            builder.append(", returnBitfield9=").append(returnBitfield9());
        }
        if (hasReturnBitfield10()) {
            builder.append(", returnBitfield10=").append(returnBitfield10());
        }
        if (hasReturnBitfield11()) {
            builder.append(", returnBitfield11=").append(returnBitfield11());
        }
        if (hasReturnBitfield12()) {
            builder.append(", returnBitfield12=").append(returnBitfield12());
        }
        if (hasReturnBitfield13()) {
            builder.append(", returnBitfield13=").append(returnBitfield13());
        }
        if (hasReturnBitfield14()) {
            builder.append(", returnBitfield14=").append(returnBitfield14());
        }
        if (hasReturnBitfield15()) {
            builder.append(", returnBitfield15=").append(returnBitfield15());
        }
        if (hasReturnBitfield16()) {
            builder.append(", returnBitfield16=").append(returnBitfield16());
        }
        if (hasReturnBitfield17()) {
            builder.append(", returnBitfield17=").append(returnBitfield17());
        }
        if (hasReturnBitfield18()) {
            builder.append(", returnBitfield18=").append(returnBitfield18());
        }
        if (hasReturnBitfield19()) {
            builder.append(", returnBitfield19=").append(returnBitfield19());
        }
        if (hasSymbol()) {
            builder.append(", symbol=").append(symbol());
        }
        if (hasSymbolSfx()) {
            builder.append(", symbolSfx=").append(symbolSfx());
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
        if (hasSubLiquidityIndicator()) {
            SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
            if (subLiquidityIndicator == null) {
                builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
            }
            else {
                builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
