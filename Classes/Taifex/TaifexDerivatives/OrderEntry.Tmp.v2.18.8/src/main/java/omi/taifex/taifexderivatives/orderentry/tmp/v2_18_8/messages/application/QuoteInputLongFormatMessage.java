package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.branches.SymLongSymbolX;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.BidPxField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.BidSizeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.CmIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.ExecTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.FcmIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.InfoSourceField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.InvestorAcnoField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.InvestorFlagField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.OfferPxField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.OfferSizeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.OrdIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.OrderNoField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.OrderSourceField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.PositionEffectField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.SymbolTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.TimeInForceField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.fields.UserDefineField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Field;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.Message;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.types.PrintOptions;

/**
 * Represents the QuoteInputLongFormatMessage message from the OrderEntry protocol.
 *
 * <p>Quote input, sent by a market maker to Taifex to add, cancel, decrease, reprice one side of or query a quote, naming its product in the long product format.</p>
 */
public final class QuoteInputLongFormatMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u008B';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 86;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quote Input Long Format Message";

    /**
     * Execution type.
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * Clearing member ID, read from the FCM ID Mapping File P06.
     */
    private final CmIdField cmId = new CmIdField();

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     */
    private final FcmIdField fcmId = new FcmIdField();

    /**
     * Order No, whose five characters may all be alphanumeric.
     */
    private final OrderNoField orderNo = new OrderNoField();

    /**
     * Order serial No, a number of at most seven digits.
     */
    private final OrdIdField ordId = new OrdIdField();

    /**
     * FCM defined variable, which the trading system updates in the order status when it adds, cancels or changes an order.
     */
    private final UserDefineField userDefine = new UserDefineField();

    /**
     * Product ID format, 1 for a numeric and 2 for a text product ID.
     */
    private final SymbolTypeField symbolType = new SymbolTypeField();

    /**
     * Buy order price, an integer whose number of decimal digits is the Decimal_Locator of the product definition file.
     */
    private final BidPxField bidPx = new BidPxField();

    /**
     * Sell order price, an integer whose number of decimal digits is the Decimal_Locator of the product definition file.
     */
    private final OfferPxField offerPx = new OfferPxField();

    /**
     * Buy quantity.
     */
    private final BidSizeField bidSize = new BidSizeField();

    /**
     * Sell quantity.
     */
    private final OfferSizeField offerSize = new OfferSizeField();

    /**
     * Investor account No.
     */
    private final InvestorAcnoField investorAcno = new InvestorAcnoField();

    /**
     * Investor ID code.
     */
    private final InvestorFlagField investorFlag = new InvestorFlagField();

    /**
     * Order condition.
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Open/offset code.
     */
    private final PositionEffectField positionEffect = new PositionEffectField();

    /**
     * Order Source, naming the channel the order came through.
     */
    private final OrderSourceField orderSource = new OrderSourceField();

    /**
     * Market data source, a Vendor Code for a vendor and 999 for the futures commission merchant.
     */
    private final InfoSourceField infoSource = new InfoSourceField();

    /**
     * Branch
     */
    private final SymLongSymbolX symLongSymbolX = new SymLongSymbolX();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(execType, cmId, fcmId, orderNo, ordId, userDefine, symbolType, bidPx, offerPx, bidSize, offerSize, investorAcno, investorFlag, timeInForce, positionEffect, orderSource, infoSource);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Execution type.
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * Clearing member ID, read from the FCM ID Mapping File P06.
     *
     * @return the CmId field
     */
    public CmIdField cmId() {
        return cmId;
    }

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     *
     * @return the FcmId field
     */
    public FcmIdField fcmId() {
        return fcmId;
    }

    /**
     * Order No, whose five characters may all be alphanumeric.
     *
     * @return the OrderNo field
     */
    public OrderNoField orderNo() {
        return orderNo;
    }

    /**
     * Order serial No, a number of at most seven digits.
     *
     * @return the OrdId field
     */
    public OrdIdField ordId() {
        return ordId;
    }

    /**
     * FCM defined variable, which the trading system updates in the order status when it adds, cancels or changes an order.
     *
     * @return the UserDefine field
     */
    public UserDefineField userDefine() {
        return userDefine;
    }

    /**
     * Product ID format, 1 for a numeric and 2 for a text product ID.
     *
     * @return the SymbolType field
     */
    public SymbolTypeField symbolType() {
        return symbolType;
    }

    /**
     * Buy order price, an integer whose number of decimal digits is the Decimal_Locator of the product definition file.
     *
     * @return the BidPx field
     */
    public BidPxField bidPx() {
        return bidPx;
    }

    /**
     * Sell order price, an integer whose number of decimal digits is the Decimal_Locator of the product definition file.
     *
     * @return the OfferPx field
     */
    public OfferPxField offerPx() {
        return offerPx;
    }

    /**
     * Buy quantity.
     *
     * @return the BidSize field
     */
    public BidSizeField bidSize() {
        return bidSize;
    }

    /**
     * Sell quantity.
     *
     * @return the OfferSize field
     */
    public OfferSizeField offerSize() {
        return offerSize;
    }

    /**
     * Investor account No.
     *
     * @return the InvestorAcno field
     */
    public InvestorAcnoField investorAcno() {
        return investorAcno;
    }

    /**
     * Investor ID code.
     *
     * @return the InvestorFlag field
     */
    public InvestorFlagField investorFlag() {
        return investorFlag;
    }

    /**
     * Order condition.
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Open/offset code.
     *
     * @return the PositionEffect field
     */
    public PositionEffectField positionEffect() {
        return positionEffect;
    }

    /**
     * Order Source, naming the channel the order came through.
     *
     * @return the OrderSource field
     */
    public OrderSourceField orderSource() {
        return orderSource;
    }

    /**
     * Market data source, a Vendor Code for a vendor and 999 for the futures commission merchant.
     *
     * @return the InfoSource field
     */
    public InfoSourceField infoSource() {
        return infoSource;
    }

    /**
     * Branch
     *
     * @return the SymLongSymbolX record
     */
    public SymLongSymbolX symLongSymbolX() {
        return symLongSymbolX;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + symLongSymbolX.byteLength() - SymLongSymbolX.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 1;
        cursor += 2;
        cursor += 2;
        cursor += 5;
        cursor += 4;
        cursor += 8;
        cursor += 1;
        cursor = symLongSymbolX.padding(runs, cursor);
        cursor += 4;
        cursor += 4;
        cursor += 2;
        cursor += 2;
        cursor += 4;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 3;
        return cursor;
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!cmId.parse(data, cursor)) {
            return false;
        }
        cursor += CmIdField.BYTE_LENGTH;
        if (!fcmId.parse(data, cursor)) {
            return false;
        }
        cursor += FcmIdField.BYTE_LENGTH;
        if (!orderNo.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNoField.BYTE_LENGTH;
        if (!ordId.parse(data, cursor)) {
            return false;
        }
        cursor += OrdIdField.BYTE_LENGTH;
        if (!userDefine.parse(data, cursor)) {
            return false;
        }
        cursor += UserDefineField.BYTE_LENGTH;
        if (!symbolType.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolTypeField.BYTE_LENGTH;
        if (!symLongSymbolX.parseFrom(symbolType, data, cursor, end - 23)) {
            return false;
        }
        cursor += symLongSymbolX.byteLength();
        if (end - cursor < 23) {
            return false;
        }
        if (!bidPx.parse(data, cursor)) {
            return false;
        }
        cursor += BidPxField.BYTE_LENGTH;
        if (!offerPx.parse(data, cursor)) {
            return false;
        }
        cursor += OfferPxField.BYTE_LENGTH;
        if (!bidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeField.BYTE_LENGTH;
        if (!offerSize.parse(data, cursor)) {
            return false;
        }
        cursor += OfferSizeField.BYTE_LENGTH;
        if (!investorAcno.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorAcnoField.BYTE_LENGTH;
        if (!investorFlag.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorFlagField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!positionEffect.parse(data, cursor)) {
            return false;
        }
        cursor += PositionEffectField.BYTE_LENGTH;
        if (!orderSource.parse(data, cursor)) {
            return false;
        }
        cursor += OrderSourceField.BYTE_LENGTH;
        return infoSource.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        symLongSymbolX.writeKey(symbolType);
        int cursor = offset;
        cursor = execType.encode(data, cursor);
        cursor = cmId.encode(data, cursor);
        cursor = fcmId.encode(data, cursor);
        cursor = orderNo.encode(data, cursor);
        cursor = ordId.encode(data, cursor);
        cursor = userDefine.encode(data, cursor);
        cursor = symbolType.encode(data, cursor);
        cursor = symLongSymbolX.encode(data, cursor);
        cursor = bidPx.encode(data, cursor);
        cursor = offerPx.encode(data, cursor);
        cursor = bidSize.encode(data, cursor);
        cursor = offerSize.encode(data, cursor);
        cursor = investorAcno.encode(data, cursor);
        cursor = investorFlag.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = positionEffect.encode(data, cursor);
        cursor = orderSource.encode(data, cursor);
        cursor = infoSource.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        symLongSymbolX.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (field != symbolType && !field.isRecognized()) {
                return false;
            }
        }
        return symLongSymbolX.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != symbolType && !field.isValid()) {
                return false;
            }
        }
        if (!symLongSymbolX.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "ExecType" -> Optional.of(execType);
            case "CmId" -> Optional.of(cmId);
            case "FcmId" -> Optional.of(fcmId);
            case "OrderNo" -> Optional.of(orderNo);
            case "OrdId" -> Optional.of(ordId);
            case "UserDefine" -> Optional.of(userDefine);
            case "SymbolType" -> Optional.of(symbolType);
            case "BidPx" -> Optional.of(bidPx);
            case "OfferPx" -> Optional.of(offerPx);
            case "BidSize" -> Optional.of(bidSize);
            case "OfferSize" -> Optional.of(offerSize);
            case "InvestorAcno" -> Optional.of(investorAcno);
            case "InvestorFlag" -> Optional.of(investorFlag);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "PositionEffect" -> Optional.of(positionEffect);
            case "OrderSource" -> Optional.of(orderSource);
            case "InfoSource" -> Optional.of(infoSource);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof QuoteInputLongFormatMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(symLongSymbolX.diffFields(message.symLongSymbolX));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            symLongSymbolX.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        symLongSymbolX.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuoteInputLongFormatMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && symLongSymbolX.equals(message.symLongSymbolX);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, symLongSymbolX);
    }
}
