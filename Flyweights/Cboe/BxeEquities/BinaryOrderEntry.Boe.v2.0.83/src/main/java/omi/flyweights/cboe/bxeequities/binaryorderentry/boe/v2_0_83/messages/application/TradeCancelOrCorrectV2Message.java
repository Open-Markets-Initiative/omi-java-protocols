package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.messages.application;

import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.Capacity;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.IdSource;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums.Side;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.types.Codec;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.types.Flyweight;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.types.Message;
import omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.types.TextView;

/**
 * Represents the TradeCancelOrCorrectV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Trade Cancel or Correct V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelOrCorrectV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancel Or Correct V 2 Message";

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
     * Where {@link #tradeCancelorCorrectV2ReturnBitfield1()} starts, from the message's start.
     */
    public static final int TRADE_CANCELOR_CORRECT_V2_RETURN_BITFIELD_1_OFFSET = 84;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView lastMktView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelOrCorrectV2Message() {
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
        if (hasTradeCancelorCorrectV2ReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield19()) {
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
        if (hasCurrency()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasIdSource()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityId()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityExchange()) {
            length += 4;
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
        if (hasCorrectedSize()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLastMkt()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the Cboe match- ing engine (not the time the message was sent). Nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. Day-unique ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe (—). A leading tilde (˜) cannot be sent on any ClOrdID and will result in a reject. These are reserved for internal use by Cboe and could be received as a result of a system-generated ClOrdID. If the ClOrdID matches a live order, the order will be rejected as a duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live or- ders, which includes long-lived persisting GTC/GTD orders. However, we strongly recommend that you keep your ClOrdID val- ues at least day-unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to OrderID (37) in Cboe FIX. Order identifier supplied by Cboe. This identi- fier corresponds to the identifiers used in Cboe market data products.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Corresponds to ExecRefID (19) in Cboe FIX. Refers to the ExecID (o)f the fill being cancelled or corrected.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execRefId() {
        return Codec.getLongLE(buffer, offset + EXEC_REF_ID_OFFSET);
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell 5 = Sell Short 6 = Sell Short Exempt H = Sell Undisclosed
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell 5 = Sell Short 6 = Sell Short Exempt H = Sell Undisclosed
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
     * Corresponds to LastShares (32) in Cboe FIX. Executed share quantity. If the LargeSize op- tional field is specified, that value holds pre- cedance over this field.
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
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield1()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield1() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield1()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + TRADE_CANCELOR_CORRECT_V2_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield1TradeCancelorCorrectV2ReturnBitfield1Side() {
        return (tradeCancelorCorrectV2ReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield1TradeCancelorCorrectV2ReturnBitfield1PegDifference() {
        return ((tradeCancelorCorrectV2ReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield1TradeCancelorCorrectV2ReturnBitfield1Price() {
        return ((tradeCancelorCorrectV2ReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield1TradeCancelorCorrectV2ReturnBitfield1ExecInst() {
        return ((tradeCancelorCorrectV2ReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield1TradeCancelorCorrectV2ReturnBitfield1OrdType() {
        return ((tradeCancelorCorrectV2ReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield1TradeCancelorCorrectV2ReturnBitfield1TimeInForce() {
        return ((tradeCancelorCorrectV2ReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield1TradeCancelorCorrectV2ReturnBitfield1MinQty() {
        return ((tradeCancelorCorrectV2ReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield1()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield1TradeCancelorCorrectV2ReturnBitfield1MaxRemovePct() {
        return ((tradeCancelorCorrectV2ReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield2()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield2() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield2()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield2());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2Symbol() {
        return (tradeCancelorCorrectV2ReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2SymbolSfx() {
        return ((tradeCancelorCorrectV2ReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2Currency() {
        return ((tradeCancelorCorrectV2ReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2IdSource() {
        return ((tradeCancelorCorrectV2ReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2SecurityId() {
        return ((tradeCancelorCorrectV2ReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2SecurityExchange() {
        return ((tradeCancelorCorrectV2ReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2Capacity() {
        return ((tradeCancelorCorrectV2ReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield2()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2ContraTrader() {
        return ((tradeCancelorCorrectV2ReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield2() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield3()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield3() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield3()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield3());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield3TradeCancelorCorrectV2ReturnBitfield3Account() {
        return (tradeCancelorCorrectV2ReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield3TradeCancelorCorrectV2ReturnBitfield3ClearingFirm() {
        return ((tradeCancelorCorrectV2ReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield3TradeCancelorCorrectV2ReturnBitfield3ClearingAccount() {
        return ((tradeCancelorCorrectV2ReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield3TradeCancelorCorrectV2ReturnBitfield3DisplayIndicator() {
        return ((tradeCancelorCorrectV2ReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield3TradeCancelorCorrectV2ReturnBitfield3MaxFloor() {
        return ((tradeCancelorCorrectV2ReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield3TradeCancelorCorrectV2ReturnBitfield3DiscretionAmount() {
        return ((tradeCancelorCorrectV2ReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield3TradeCancelorCorrectV2ReturnBitfield3OrderQty() {
        return ((tradeCancelorCorrectV2ReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield3()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield3TradeCancelorCorrectV2ReturnBitfield3PreventMatch() {
        return ((tradeCancelorCorrectV2ReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield3() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield4()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield4() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield4()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield4());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4MaturityDate() {
        return (tradeCancelorCorrectV2ReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4StrikePrice() {
        return ((tradeCancelorCorrectV2ReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4PutOrCall() {
        return ((tradeCancelorCorrectV2ReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4OpenClose() {
        return ((tradeCancelorCorrectV2ReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4ClOrdIdBatch() {
        return ((tradeCancelorCorrectV2ReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4CorrectedSize() {
        return ((tradeCancelorCorrectV2ReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4PartyId() {
        return ((tradeCancelorCorrectV2ReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield4()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4AccessFee() {
        return ((tradeCancelorCorrectV2ReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield4() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield5()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield5() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield5()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield5());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield5TradeCancelorCorrectV2ReturnBitfield5OrigClOrdId() {
        return (tradeCancelorCorrectV2ReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield5TradeCancelorCorrectV2ReturnBitfield5LeavesQty() {
        return ((tradeCancelorCorrectV2ReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield5TradeCancelorCorrectV2ReturnBitfield5LastShares() {
        return ((tradeCancelorCorrectV2ReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 5 Last Price
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield5TradeCancelorCorrectV2ReturnBitfield5LastPrice() {
        return ((tradeCancelorCorrectV2ReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield5TradeCancelorCorrectV2ReturnBitfield5DisplayPrice() {
        return ((tradeCancelorCorrectV2ReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield5TradeCancelorCorrectV2ReturnBitfield5WorkingPrice() {
        return ((tradeCancelorCorrectV2ReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield5TradeCancelorCorrectV2ReturnBitfield5BaseLiquidityIndicator() {
        return ((tradeCancelorCorrectV2ReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield5()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield5TradeCancelorCorrectV2ReturnBitfield5ExpireTime() {
        return ((tradeCancelorCorrectV2ReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield5() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield6()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield6() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield6()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield6());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield6TradeCancelorCorrectV2ReturnBitfield6SecondaryOrderId() {
        return (tradeCancelorCorrectV2ReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield6TradeCancelorCorrectV2ReturnBitfield6Ccp() {
        return ((tradeCancelorCorrectV2ReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield6TradeCancelorCorrectV2ReturnBitfield6ContraCapacity() {
        return ((tradeCancelorCorrectV2ReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield6TradeCancelorCorrectV2ReturnBitfield6AttributedQuote() {
        return ((tradeCancelorCorrectV2ReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield6TradeCancelorCorrectV2ReturnBitfield6ExtExecInst() {
        return ((tradeCancelorCorrectV2ReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield6TradeCancelorCorrectV2ReturnBitfield6BulkOrderIds() {
        return ((tradeCancelorCorrectV2ReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield6TradeCancelorCorrectV2ReturnBitfield6BulkRejectReasons() {
        return ((tradeCancelorCorrectV2ReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield6()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield6TradeCancelorCorrectV2ReturnBitfield6PartyRole() {
        return ((tradeCancelorCorrectV2ReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield6() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield7()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield7() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield7()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield7());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7SubLiquidityIndicator() {
        return (tradeCancelorCorrectV2ReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7TradeReportTypeReturn() {
        return ((tradeCancelorCorrectV2ReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7TradePublishIndReturn() {
        return ((tradeCancelorCorrectV2ReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7Text() {
        return ((tradeCancelorCorrectV2ReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7Bid() {
        return ((tradeCancelorCorrectV2ReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7Offer() {
        return ((tradeCancelorCorrectV2ReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7LargeSize() {
        return ((tradeCancelorCorrectV2ReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield7()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7LastMkt() {
        return ((tradeCancelorCorrectV2ReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield7() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield8()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield8() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield8()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield8());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield8TradeCancelorCorrectV2ReturnBitfield8FeeCode() {
        return (tradeCancelorCorrectV2ReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield8TradeCancelorCorrectV2ReturnBitfield8EchoText() {
        return ((tradeCancelorCorrectV2ReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield8TradeCancelorCorrectV2ReturnBitfield8StopPx() {
        return ((tradeCancelorCorrectV2ReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield8TradeCancelorCorrectV2ReturnBitfield8RoutingInst() {
        return ((tradeCancelorCorrectV2ReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield8TradeCancelorCorrectV2ReturnBitfield8RoutStrategy() {
        return ((tradeCancelorCorrectV2ReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield8TradeCancelorCorrectV2ReturnBitfield8RouteDeliveryMethod() {
        return ((tradeCancelorCorrectV2ReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield8TradeCancelorCorrectV2ReturnBitfield8ExDestination() {
        return ((tradeCancelorCorrectV2ReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield8()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield8TradeCancelorCorrectV2ReturnBitfield8TradeReportRefId() {
        return ((tradeCancelorCorrectV2ReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield8() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield9()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield9() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield9()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield9());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield9TradeCancelorCorrectV2ReturnBitfield9MarketingFeeCode() {
        return (tradeCancelorCorrectV2ReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield9TradeCancelorCorrectV2ReturnBitfield9TargetPartyId() {
        return ((tradeCancelorCorrectV2ReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield9TradeCancelorCorrectV2ReturnBitfield9AuctionId() {
        return ((tradeCancelorCorrectV2ReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield9TradeCancelorCorrectV2ReturnBitfield9OrderCategory() {
        return ((tradeCancelorCorrectV2ReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield9TradeCancelorCorrectV2ReturnBitfield9LiquidityProvision() {
        return ((tradeCancelorCorrectV2ReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield9TradeCancelorCorrectV2ReturnBitfield9CmtaNumber() {
        return ((tradeCancelorCorrectV2ReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield9TradeCancelorCorrectV2ReturnBitfield9CrossType() {
        return ((tradeCancelorCorrectV2ReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield9()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield9TradeCancelorCorrectV2ReturnBitfield9CrossPrioritization() {
        return ((tradeCancelorCorrectV2ReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield9() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield10()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield10() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield10()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield10());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield10TradeCancelorCorrectV2ReturnBitfield10CrossId() {
        return (tradeCancelorCorrectV2ReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield10TradeCancelorCorrectV2ReturnBitfield10AllocQty() {
        return ((tradeCancelorCorrectV2ReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield10TradeCancelorCorrectV2ReturnBitfield10GiveUpFirmId() {
        return ((tradeCancelorCorrectV2ReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield10TradeCancelorCorrectV2ReturnBitfield10RoutingFirmId() {
        return ((tradeCancelorCorrectV2ReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield10TradeCancelorCorrectV2ReturnBitfield10WaiverType() {
        return ((tradeCancelorCorrectV2ReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield10TradeCancelorCorrectV2ReturnBitfield10CrossExclusionIndicator() {
        return ((tradeCancelorCorrectV2ReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield10TradeCancelorCorrectV2ReturnBitfield10PriceFormation() {
        return ((tradeCancelorCorrectV2ReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield10()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield10TradeCancelorCorrectV2ReturnBitfield10ClientQualifiedRole() {
        return ((tradeCancelorCorrectV2ReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield10() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield11()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield11() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield11()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield11());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield11TradeCancelorCorrectV2ReturnBitfield11ClientId() {
        return (tradeCancelorCorrectV2ReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield11TradeCancelorCorrectV2ReturnBitfield11InvestorId() {
        return ((tradeCancelorCorrectV2ReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield11TradeCancelorCorrectV2ReturnBitfield11ExecutorId() {
        return ((tradeCancelorCorrectV2ReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield11TradeCancelorCorrectV2ReturnBitfield11OrderOrigination() {
        return ((tradeCancelorCorrectV2ReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 11 Algorithmic Indicator
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield11TradeCancelorCorrectV2ReturnBitfield11AlgorithmicIndicator() {
        return ((tradeCancelorCorrectV2ReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield11TradeCancelorCorrectV2ReturnBitfield11DeferralReason() {
        return ((tradeCancelorCorrectV2ReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield11TradeCancelorCorrectV2ReturnBitfield11InvestorQualifiedRole() {
        return ((tradeCancelorCorrectV2ReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield11()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield11TradeCancelorCorrectV2ReturnBitfield11ExecutorQualifiedRole() {
        return ((tradeCancelorCorrectV2ReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield11() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield12()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield12() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield12()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield12());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield12TradeCancelorCorrectV2ReturnBitfield12CtiCode() {
        return (tradeCancelorCorrectV2ReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield12TradeCancelorCorrectV2ReturnBitfield12ManualOrderIndicator() {
        return ((tradeCancelorCorrectV2ReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield12TradeCancelorCorrectV2ReturnBitfield12OperatorId() {
        return ((tradeCancelorCorrectV2ReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield12TradeCancelorCorrectV2ReturnBitfield12TradeDate() {
        return ((tradeCancelorCorrectV2ReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield12TradeCancelorCorrectV2ReturnBitfield12ClearingPrice() {
        return ((tradeCancelorCorrectV2ReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield12TradeCancelorCorrectV2ReturnBitfield12ClearingSize() {
        return ((tradeCancelorCorrectV2ReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield12TradeCancelorCorrectV2ReturnBitfield12ClearingSymbol() {
        return ((tradeCancelorCorrectV2ReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield12()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield12TradeCancelorCorrectV2ReturnBitfield12ClearingOptionalData() {
        return ((tradeCancelorCorrectV2ReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield12() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield13()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield13() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield13()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield13());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield13TradeCancelorCorrectV2ReturnBitfield13CumQty() {
        return (tradeCancelorCorrectV2ReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield13TradeCancelorCorrectV2ReturnBitfield13DayOrderQty() {
        return ((tradeCancelorCorrectV2ReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield13TradeCancelorCorrectV2ReturnBitfield13DayCumQty() {
        return ((tradeCancelorCorrectV2ReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield13TradeCancelorCorrectV2ReturnBitfield13AvgPx() {
        return ((tradeCancelorCorrectV2ReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield13TradeCancelorCorrectV2ReturnBitfield13DayAvgPx() {
        return ((tradeCancelorCorrectV2ReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield13TradeCancelorCorrectV2ReturnBitfield13PendingStatus() {
        return ((tradeCancelorCorrectV2ReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield13TradeCancelorCorrectV2ReturnBitfield13DrillThruProtection() {
        return ((tradeCancelorCorrectV2ReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield13()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield13TradeCancelorCorrectV2ReturnBitfield13MultilegReportingType() {
        return ((tradeCancelorCorrectV2ReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield13() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield14()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield14() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield14()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield14());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield14TradeCancelorCorrectV2ReturnBitfield14LegCfiCode() {
        return (tradeCancelorCorrectV2ReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield14TradeCancelorCorrectV2ReturnBitfield14LegMaturityDate() {
        return ((tradeCancelorCorrectV2ReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield14TradeCancelorCorrectV2ReturnBitfield14LegStrikePrice() {
        return ((tradeCancelorCorrectV2ReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 14 Quote Room Id
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield14TradeCancelorCorrectV2ReturnBitfield14QuoteRoomId() {
        return ((tradeCancelorCorrectV2ReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield14TradeCancelorCorrectV2ReturnBitfield14SecondaryExecId() {
        return ((tradeCancelorCorrectV2ReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield14TradeCancelorCorrectV2ReturnBitfield14UserRequestId() {
        return ((tradeCancelorCorrectV2ReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 14 Username
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield14TradeCancelorCorrectV2ReturnBitfield14Username() {
        return ((tradeCancelorCorrectV2ReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield14()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield14TradeCancelorCorrectV2ReturnBitfield14UserStatus() {
        return ((tradeCancelorCorrectV2ReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield14() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield15()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield15() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield15()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield15());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield15TradeCancelorCorrectV2ReturnBitfield15TradeReportingIndicator() {
        return (tradeCancelorCorrectV2ReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield15TradeCancelorCorrectV2ReturnBitfield15EquityPartyId() {
        return ((tradeCancelorCorrectV2ReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield15TradeCancelorCorrectV2ReturnBitfield15EquityNbboProtect() {
        return ((tradeCancelorCorrectV2ReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield15TradeCancelorCorrectV2ReturnBitfield15MassCancelId() {
        return ((tradeCancelorCorrectV2ReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield15TradeCancelorCorrectV2ReturnBitfield15TradePublishInd() {
        return ((tradeCancelorCorrectV2ReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield15TradeCancelorCorrectV2ReturnBitfield15ReportTime() {
        return ((tradeCancelorCorrectV2ReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield15TradeCancelorCorrectV2ReturnBitfield15LegSymbolSfx() {
        return ((tradeCancelorCorrectV2ReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield15()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield15TradeCancelorCorrectV2ReturnBitfield15ClientIdAttr() {
        return ((tradeCancelorCorrectV2ReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield15() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield16()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield16() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield16()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield16());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield16TradeCancelorCorrectV2ReturnBitfield16FrequentTraderId() {
        return (tradeCancelorCorrectV2ReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield16TradeCancelorCorrectV2ReturnBitfield16SessionEligibility() {
        return ((tradeCancelorCorrectV2ReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield16TradeCancelorCorrectV2ReturnBitfield16ComboOrder() {
        return ((tradeCancelorCorrectV2ReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield16TradeCancelorCorrectV2ReturnBitfield16Compression() {
        return ((tradeCancelorCorrectV2ReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield16TradeCancelorCorrectV2ReturnBitfield16FloorDestination() {
        return ((tradeCancelorCorrectV2ReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield16TradeCancelorCorrectV2ReturnBitfield16FloorRoutingInst() {
        return ((tradeCancelorCorrectV2ReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 16 Multi Class Spread
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield16TradeCancelorCorrectV2ReturnBitfield16MultiClassSpread() {
        return ((tradeCancelorCorrectV2ReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield16()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield16TradeCancelorCorrectV2ReturnBitfield16OrderOrigin() {
        return ((tradeCancelorCorrectV2ReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield16() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield17()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield17() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield17()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield17());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield17TradeCancelorCorrectV2ReturnBitfield17PriceType() {
        return (tradeCancelorCorrectV2ReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield17TradeCancelorCorrectV2ReturnBitfield17StrategyId() {
        return ((tradeCancelorCorrectV2ReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield17TradeCancelorCorrectV2ReturnBitfield17TradingSessionId() {
        return ((tradeCancelorCorrectV2ReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield17TradeCancelorCorrectV2ReturnBitfield17TradeThroughAlertType() {
        return ((tradeCancelorCorrectV2ReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield17TradeCancelorCorrectV2ReturnBitfield17SenderLocationId() {
        return ((tradeCancelorCorrectV2ReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield17TradeCancelorCorrectV2ReturnBitfield17FloorTraderAcronym() {
        return ((tradeCancelorCorrectV2ReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield17TradeCancelorCorrectV2ReturnBitfield17ExecLegCfiCode() {
        return ((tradeCancelorCorrectV2ReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield17()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield17TradeCancelorCorrectV2ReturnBitfield17CustOrderHandlingInst() {
        return ((tradeCancelorCorrectV2ReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield17() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield18()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield18() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield18()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield18());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 18 Account Type
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield18TradeCancelorCorrectV2ReturnBitfield18AccountType() {
        return (tradeCancelorCorrectV2ReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield18TradeCancelorCorrectV2ReturnBitfield18CrossInitiator() {
        return ((tradeCancelorCorrectV2ReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield18TradeCancelorCorrectV2ReturnBitfield18Subreason() {
        return ((tradeCancelorCorrectV2ReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield18TradeCancelorCorrectV2ReturnBitfield18CrossTradeFlag() {
        return ((tradeCancelorCorrectV2ReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 18 Leg Price
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield18TradeCancelorCorrectV2ReturnBitfield18LegPrice() {
        return ((tradeCancelorCorrectV2ReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 18 Held Indicator
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield18TradeCancelorCorrectV2ReturnBitfield18HeldIndicator() {
        return ((tradeCancelorCorrectV2ReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield18TradeCancelorCorrectV2ReturnBitfield18LocateBroker() {
        return ((tradeCancelorCorrectV2ReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 18 Multi Juris Reporting Ind
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield18()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield18TradeCancelorCorrectV2ReturnBitfield18MultiJurisReportingInd() {
        return ((tradeCancelorCorrectV2ReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield18() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #tradeCancelorCorrectV2ReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradeCancelorCorrectV2ReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet TradeCancelorCorrectV2 byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasTradeCancelorCorrectV2ReturnBitfield19()} says it is not on the wire
     */
    public byte tradeCancelorCorrectV2ReturnBitfield19() {
        if (!hasTradeCancelorCorrectV2ReturnBitfield19()) {
            throw new IllegalStateException("Trade Cancelor Correct V 2 Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradeCancelorCorrectV2ReturnBitfield19());
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 19 Reserved 1
     *
     * @return bit 0 of {@link #tradeCancelorCorrectV2ReturnBitfield19()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield19TradeCancelorCorrectV2ReturnBitfield19Reserved1() {
        return (tradeCancelorCorrectV2ReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 19 Reserved 2
     *
     * @return bit 1 of {@link #tradeCancelorCorrectV2ReturnBitfield19()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield19TradeCancelorCorrectV2ReturnBitfield19Reserved2() {
        return ((tradeCancelorCorrectV2ReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 19 Reserved 4
     *
     * @return bit 2 of {@link #tradeCancelorCorrectV2ReturnBitfield19()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield19TradeCancelorCorrectV2ReturnBitfield19Reserved4() {
        return ((tradeCancelorCorrectV2ReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 19 Reserved 8
     *
     * @return bit 3 of {@link #tradeCancelorCorrectV2ReturnBitfield19()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield19TradeCancelorCorrectV2ReturnBitfield19Reserved8() {
        return ((tradeCancelorCorrectV2ReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #tradeCancelorCorrectV2ReturnBitfield19()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield19TradeCancelorCorrectV2ReturnBitfield19IntraFirmTradeInd() {
        return ((tradeCancelorCorrectV2ReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 19 Reserved 32
     *
     * @return bit 5 of {@link #tradeCancelorCorrectV2ReturnBitfield19()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield19TradeCancelorCorrectV2ReturnBitfield19Reserved32() {
        return ((tradeCancelorCorrectV2ReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 19 Reserved 64
     *
     * @return bit 6 of {@link #tradeCancelorCorrectV2ReturnBitfield19()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield19TradeCancelorCorrectV2ReturnBitfield19Reserved64() {
        return ((tradeCancelorCorrectV2ReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Trade Cancelor Correct V 2 Return Bitfield 19 Reserved 128
     *
     * @return bit 7 of {@link #tradeCancelorCorrectV2ReturnBitfield19()}
     */
    public boolean tradeCancelorCorrectV2ReturnBitfield19TradeCancelorCorrectV2ReturnBitfield19Reserved128() {
        return ((tradeCancelorCorrectV2ReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfTradeCancelorCorrectV2ReturnBitfield19() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbol() {
        return (numberOfReturnBitfields() >= 2L) && (hasTradeCancelorCorrectV2ReturnBitfield2() && tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2Symbol());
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
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #currency()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCurrency() {
        return (numberOfReturnBitfields() >= 2L) && (hasTradeCancelorCorrectV2ReturnBitfield2() && tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2Currency());
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public TextView currency() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return currencyView.wrap(buffer, offset + offsetOfCurrency());
    }

    /**
     * Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public long currencyRaw() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfCurrency());
    }

    private int offsetOfCurrency() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfReturnBitfields() >= 2L) && (hasTradeCancelorCorrectV2ReturnBitfield2() && tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2IdSource());
    }

    /**
     * Id Source
     *
     * @return the value, or null when the protocol declares none for {@link #idSourceRaw()}
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public IdSource idSource() {
        return IdSource.get(idSourceRaw());
    }

    /**
     * Id Source
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public char idSourceRaw() {
        if (!hasIdSource()) {
            throw new IllegalStateException("Id Source is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfIdSource()) & 0xFF);
    }

    private int offsetOfIdSource() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfReturnBitfields() >= 2L) && (hasTradeCancelorCorrectV2ReturnBitfield2() && tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2SecurityId());
    }

    /**
     * Security Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityId()} says it is not on the wire
     */
    public TextView securityId() {
        if (!hasSecurityId()) {
            throw new IllegalStateException("Security Id is not on the wire");
        }
        return securityIdView.wrap(buffer, offset + offsetOfSecurityId());
    }

    private int offsetOfSecurityId() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #securityExchange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityExchange() {
        return (numberOfReturnBitfields() >= 2L) && (hasTradeCancelorCorrectV2ReturnBitfield2() && tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2SecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public TextView securityExchange() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return securityExchangeView.wrap(buffer, offset + offsetOfSecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public long securityExchangeRaw() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfSecurityExchange()) & 0xFFFFFFFFL);
    }

    private int offsetOfSecurityExchange() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasTradeCancelorCorrectV2ReturnBitfield2() && tradeCancelorCorrectV2ReturnBitfield2TradeCancelorCorrectV2ReturnBitfield2Capacity());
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
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #correctedSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCorrectedSize() {
        return (numberOfReturnBitfields() >= 4L) && (hasTradeCancelorCorrectV2ReturnBitfield4() && tradeCancelorCorrectV2ReturnBitfield4TradeCancelorCorrectV2ReturnBitfield4CorrectedSize());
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
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #lastMkt()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastMkt() {
        return (numberOfReturnBitfields() >= 7L) && (hasTradeCancelorCorrectV2ReturnBitfield7() && tradeCancelorCorrectV2ReturnBitfield7TradeCancelorCorrectV2ReturnBitfield7LastMkt());
    }

    /**
     * Last Mkt
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasLastMkt()} says it is not on the wire
     */
    public TextView lastMkt() {
        if (!hasLastMkt()) {
            throw new IllegalStateException("Last Mkt is not on the wire");
        }
        return lastMktView.wrap(buffer, offset + offsetOfLastMkt());
    }

    /**
     * Last Mkt
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasLastMkt()} says it is not on the wire
     */
    public long lastMktRaw() {
        if (!hasLastMkt()) {
            throw new IllegalStateException("Last Mkt is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfLastMkt()) & 0xFFFFFFFFL);
    }

    private int offsetOfLastMkt() {
        return 84 + (hasTradeCancelorCorrectV2ReturnBitfield1() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield2() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield3() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield4() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield5() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield6() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield7() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield8() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield9() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield10() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield11() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield12() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield13() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield14() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield15() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield16() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield17() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield18() ? 1 : 0) + (hasTradeCancelorCorrectV2ReturnBitfield19() ? 1 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0);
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
        if (hasTradeCancelorCorrectV2ReturnBitfield1()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield1=").append(tradeCancelorCorrectV2ReturnBitfield1());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield2()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield2=").append(tradeCancelorCorrectV2ReturnBitfield2());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield3()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield3=").append(tradeCancelorCorrectV2ReturnBitfield3());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield4()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield4=").append(tradeCancelorCorrectV2ReturnBitfield4());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield5()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield5=").append(tradeCancelorCorrectV2ReturnBitfield5());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield6()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield6=").append(tradeCancelorCorrectV2ReturnBitfield6());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield7()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield7=").append(tradeCancelorCorrectV2ReturnBitfield7());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield8()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield8=").append(tradeCancelorCorrectV2ReturnBitfield8());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield9()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield9=").append(tradeCancelorCorrectV2ReturnBitfield9());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield10()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield10=").append(tradeCancelorCorrectV2ReturnBitfield10());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield11()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield11=").append(tradeCancelorCorrectV2ReturnBitfield11());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield12()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield12=").append(tradeCancelorCorrectV2ReturnBitfield12());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield13()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield13=").append(tradeCancelorCorrectV2ReturnBitfield13());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield14()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield14=").append(tradeCancelorCorrectV2ReturnBitfield14());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield15()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield15=").append(tradeCancelorCorrectV2ReturnBitfield15());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield16()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield16=").append(tradeCancelorCorrectV2ReturnBitfield16());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield17()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield17=").append(tradeCancelorCorrectV2ReturnBitfield17());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield18()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield18=").append(tradeCancelorCorrectV2ReturnBitfield18());
        }
        if (hasTradeCancelorCorrectV2ReturnBitfield19()) {
            builder.append(", tradeCancelorCorrectV2ReturnBitfield19=").append(tradeCancelorCorrectV2ReturnBitfield19());
        }
        if (hasSymbol()) {
            builder.append(", symbol=").append(symbol());
        }
        if (hasCurrency()) {
            builder.append(", currency=").append(currency());
        }
        if (hasIdSource()) {
            IdSource idSource = idSource();
            if (idSource == null) {
                builder.append(", idSource=").append(idSourceRaw());
            }
            else {
                builder.append(", idSource=").append(idSource.name());
            }
        }
        if (hasSecurityId()) {
            builder.append(", securityId=").append(securityId());
        }
        if (hasSecurityExchange()) {
            builder.append(", securityExchange=").append(securityExchange());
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
        if (hasCorrectedSize()) {
            builder.append(", correctedSize=").append(correctedSize());
        }
        if (hasLastMkt()) {
            builder.append(", lastMkt=").append(lastMkt());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
