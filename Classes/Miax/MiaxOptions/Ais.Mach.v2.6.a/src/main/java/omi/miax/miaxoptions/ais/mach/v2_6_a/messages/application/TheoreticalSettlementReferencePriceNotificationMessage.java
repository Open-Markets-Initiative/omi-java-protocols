package omi.miax.miaxoptions.ais.mach.v2_6_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.CallOrPutField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.ExpirationDateField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.ImbalanceQuantityUnsignedField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.ImbalanceSideField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.MatchedQuantityField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.MbbField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.MboField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.MustFillQuantityField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.NanosecondsField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.NonSaoBuyQuantityField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.NonSaoSellQuantityField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.OpeningConditionField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.OptionStateField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.PriorDayReferencePriceField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.ProductIdField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.SaoBuyQuantity1Field;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.SaoBuyQuantity2Field;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.SaoSellQuantity1Field;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.SaoSellQuantity2Field;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.SecuritySymbolField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.SettlementReferencePriceField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.SettlementReferencePriceTypeField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.StrikePriceField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.TotalBuyQuantityField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.TotalSellQuantityField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.fields.UnderlyingSymbolField;
import omi.miax.miaxoptions.ais.mach.v2_6_a.types.Field;
import omi.miax.miaxoptions.ais.mach.v2_6_a.types.Message;
import omi.miax.miaxoptions.ais.mach.v2_6_a.types.PrintOptions;

/**
 * Represents the TheoreticalSettlementReferencePriceNotificationMessage message from the Ais protocol.
 *
 * <p>This message format will be used to notify firms of the current state and Theoretical Settlement Reference Price (TSRP) or Final Settlement Reference Price (FSRP) of each option involved in settlement, on the settlement day, until the Final Settlement Price is determined.</p>
 */
public final class TheoreticalSettlementReferencePriceNotificationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'M';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 110;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Theoretical Settlement Reference Price Notification Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 102, 8 };

    /**
     * Time at which this product is added/updated on MIAX system today.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * MIAX Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Stock Symbol for the option.
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Option Security Symbol
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Expiration date of the option in YYYYMMDD format
     */
    private final ExpirationDateField expirationDate = new ExpirationDateField();

    /**
     * Explicit strike price of the option. Refer to data types for field processing notes
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Option Type
     */
    private final CallOrPutField callOrPut = new CallOrPutField();

    /**
     * Option State
     */
    private final OptionStateField optionState = new OptionStateField();

    /**
     * Reference Price of the option used for Index calculation at the end of the prior trading day
     */
    private final PriorDayReferencePriceField priorDayReferencePrice = new PriorDayReferencePriceField();

    /**
     * Current Settlement Reference Price (SRP) of the Option could be theoretical (TSRP) or final (FSRP)
     */
    private final SettlementReferencePriceField settlementReferencePrice = new SettlementReferencePriceField();

    /**
     * Type of the Settlement Reference Price
     */
    private final SettlementReferencePriceTypeField settlementReferencePriceType = new SettlementReferencePriceTypeField();

    /**
     * All open SAO Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     */
    private final SaoBuyQuantity1Field saoBuyQuantity1 = new SaoBuyQuantity1Field();

    /**
     * All open SAO Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     */
    private final SaoSellQuantity1Field saoSellQuantity1 = new SaoSellQuantity1Field();

    /**
     * All open SAO Buy liquidity at all prices
     */
    private final SaoBuyQuantity2Field saoBuyQuantity2 = new SaoBuyQuantity2Field();

    /**
     * All open SAO Sell liquidity at all prices
     */
    private final SaoSellQuantity2Field saoSellQuantity2 = new SaoSellQuantity2Field();

    /**
     * All open non-SAO Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     */
    private final NonSaoBuyQuantityField nonSaoBuyQuantity = new NonSaoBuyQuantityField();

    /**
     * All open non-SAO Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     */
    private final NonSaoSellQuantityField nonSaoSellQuantity = new NonSaoSellQuantityField();

    /**
     * Total SAO and non-SAO open Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     */
    private final TotalBuyQuantityField totalBuyQuantity = new TotalBuyQuantityField();

    /**
     * Total SAO and non-SAO open Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     */
    private final TotalSellQuantityField totalSellQuantity = new TotalSellQuantityField();

    /**
     * This is the side of the excess liquidity that is waiting to get matched. Please refer to Appendix C for details.
     */
    private final ImbalanceSideField imbalanceSide = new ImbalanceSideField();

    /**
     * Number of contracts on the Imbalance Side that cannot be matched either at a price equal or better than the Theoretical Settlement Reference Price or at expected opening price.
     */
    private final ImbalanceQuantityUnsignedField imbalanceQuantityUnsigned = new ImbalanceQuantityUnsignedField();

    /**
     * Number of unmatched contracts, on the provided Side, that must be matched at the price better than the Theoretical Settlement Reference Price.
     */
    private final MustFillQuantityField mustFillQuantity = new MustFillQuantityField();

    /**
     * Number of strategies ready to be matched (both buyers and sellers already present).
     */
    private final MatchedQuantityField matchedQuantity = new MatchedQuantityField();

    /**
     * Current Opening Condition
     */
    private final OpeningConditionField openingCondition = new OpeningConditionField();

    /**
     * MIAX Best Quote Bid
     */
    private final MbbField mbb = new MbbField();

    /**
     * MIAX Best Quote Offer
     */
    private final MboField mbo = new MboField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, productId, underlyingSymbol, securitySymbol, expirationDate, strikePrice, callOrPut, optionState, priorDayReferencePrice, settlementReferencePrice, settlementReferencePriceType, saoBuyQuantity1, saoSellQuantity1, saoBuyQuantity2, saoSellQuantity2, nonSaoBuyQuantity, nonSaoSellQuantity, totalBuyQuantity, totalSellQuantity, imbalanceSide, imbalanceQuantityUnsigned, mustFillQuantity, matchedQuantity, openingCondition, mbb, mbo);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * MIAX Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Stock Symbol for the option.
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Option Security Symbol
     *
     * @return the SecuritySymbol field
     */
    public SecuritySymbolField securitySymbol() {
        return securitySymbol;
    }

    /**
     * Expiration date of the option in YYYYMMDD format
     *
     * @return the ExpirationDate field
     */
    public ExpirationDateField expirationDate() {
        return expirationDate;
    }

    /**
     * Explicit strike price of the option. Refer to data types for field processing notes
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Option Type
     *
     * @return the CallOrPut field
     */
    public CallOrPutField callOrPut() {
        return callOrPut;
    }

    /**
     * Option State
     *
     * @return the OptionState field
     */
    public OptionStateField optionState() {
        return optionState;
    }

    /**
     * Reference Price of the option used for Index calculation at the end of the prior trading day
     *
     * @return the PriorDayReferencePrice field
     */
    public PriorDayReferencePriceField priorDayReferencePrice() {
        return priorDayReferencePrice;
    }

    /**
     * Current Settlement Reference Price (SRP) of the Option could be theoretical (TSRP) or final (FSRP)
     *
     * @return the SettlementReferencePrice field
     */
    public SettlementReferencePriceField settlementReferencePrice() {
        return settlementReferencePrice;
    }

    /**
     * Type of the Settlement Reference Price
     *
     * @return the SettlementReferencePriceType field
     */
    public SettlementReferencePriceTypeField settlementReferencePriceType() {
        return settlementReferencePriceType;
    }

    /**
     * All open SAO Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the SaoBuyQuantity1 field
     */
    public SaoBuyQuantity1Field saoBuyQuantity1() {
        return saoBuyQuantity1;
    }

    /**
     * All open SAO Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the SaoSellQuantity1 field
     */
    public SaoSellQuantity1Field saoSellQuantity1() {
        return saoSellQuantity1;
    }

    /**
     * All open SAO Buy liquidity at all prices
     *
     * @return the SaoBuyQuantity2 field
     */
    public SaoBuyQuantity2Field saoBuyQuantity2() {
        return saoBuyQuantity2;
    }

    /**
     * All open SAO Sell liquidity at all prices
     *
     * @return the SaoSellQuantity2 field
     */
    public SaoSellQuantity2Field saoSellQuantity2() {
        return saoSellQuantity2;
    }

    /**
     * All open non-SAO Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the NonSaoBuyQuantity field
     */
    public NonSaoBuyQuantityField nonSaoBuyQuantity() {
        return nonSaoBuyQuantity;
    }

    /**
     * All open non-SAO Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the NonSaoSellQuantity field
     */
    public NonSaoSellQuantityField nonSaoSellQuantity() {
        return nonSaoSellQuantity;
    }

    /**
     * Total SAO and non-SAO open Buy liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the TotalBuyQuantity field
     */
    public TotalBuyQuantityField totalBuyQuantity() {
        return totalBuyQuantity;
    }

    /**
     * Total SAO and non-SAO open Sell liquidity priced equal to or better than the Theoretical Settlement Reference Price, including Market Orders
     *
     * @return the TotalSellQuantity field
     */
    public TotalSellQuantityField totalSellQuantity() {
        return totalSellQuantity;
    }

    /**
     * This is the side of the excess liquidity that is waiting to get matched. Please refer to Appendix C for details.
     *
     * @return the ImbalanceSide field
     */
    public ImbalanceSideField imbalanceSide() {
        return imbalanceSide;
    }

    /**
     * Number of contracts on the Imbalance Side that cannot be matched either at a price equal or better than the Theoretical Settlement Reference Price or at expected opening price.
     *
     * @return the ImbalanceQuantityUnsigned field
     */
    public ImbalanceQuantityUnsignedField imbalanceQuantityUnsigned() {
        return imbalanceQuantityUnsigned;
    }

    /**
     * Number of unmatched contracts, on the provided Side, that must be matched at the price better than the Theoretical Settlement Reference Price.
     *
     * @return the MustFillQuantity field
     */
    public MustFillQuantityField mustFillQuantity() {
        return mustFillQuantity;
    }

    /**
     * Number of strategies ready to be matched (both buyers and sellers already present).
     *
     * @return the MatchedQuantity field
     */
    public MatchedQuantityField matchedQuantity() {
        return matchedQuantity;
    }

    /**
     * Current Opening Condition
     *
     * @return the OpeningCondition field
     */
    public OpeningConditionField openingCondition() {
        return openingCondition;
    }

    /**
     * MIAX Best Quote Bid
     *
     * @return the Mbb field
     */
    public MbbField mbb() {
        return mbb;
    }

    /**
     * MIAX Best Quote Offer
     *
     * @return the Mbo field
     */
    public MboField mbo() {
        return mbo;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField.BYTE_LENGTH;
        if (!expirationDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDateField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!callOrPut.parse(data, cursor)) {
            return false;
        }
        cursor += CallOrPutField.BYTE_LENGTH;
        if (!optionState.parse(data, cursor)) {
            return false;
        }
        cursor += OptionStateField.BYTE_LENGTH;
        if (!priorDayReferencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += PriorDayReferencePriceField.BYTE_LENGTH;
        if (!settlementReferencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementReferencePriceField.BYTE_LENGTH;
        if (!settlementReferencePriceType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementReferencePriceTypeField.BYTE_LENGTH;
        if (!saoBuyQuantity1.parse(data, cursor)) {
            return false;
        }
        cursor += SaoBuyQuantity1Field.BYTE_LENGTH;
        if (!saoSellQuantity1.parse(data, cursor)) {
            return false;
        }
        cursor += SaoSellQuantity1Field.BYTE_LENGTH;
        if (!saoBuyQuantity2.parse(data, cursor)) {
            return false;
        }
        cursor += SaoBuyQuantity2Field.BYTE_LENGTH;
        if (!saoSellQuantity2.parse(data, cursor)) {
            return false;
        }
        cursor += SaoSellQuantity2Field.BYTE_LENGTH;
        if (!nonSaoBuyQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += NonSaoBuyQuantityField.BYTE_LENGTH;
        if (!nonSaoSellQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += NonSaoSellQuantityField.BYTE_LENGTH;
        if (!totalBuyQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBuyQuantityField.BYTE_LENGTH;
        if (!totalSellQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSellQuantityField.BYTE_LENGTH;
        if (!imbalanceSide.parse(data, cursor)) {
            return false;
        }
        cursor += ImbalanceSideField.BYTE_LENGTH;
        if (!imbalanceQuantityUnsigned.parse(data, cursor)) {
            return false;
        }
        cursor += ImbalanceQuantityUnsignedField.BYTE_LENGTH;
        if (!mustFillQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MustFillQuantityField.BYTE_LENGTH;
        if (!matchedQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MatchedQuantityField.BYTE_LENGTH;
        if (!openingCondition.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningConditionField.BYTE_LENGTH;
        if (!mbb.parse(data, cursor)) {
            return false;
        }
        cursor += MbbField.BYTE_LENGTH;
        if (!mbo.parse(data, cursor)) {
            return false;
        }
        cursor += MboField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = securitySymbol.encode(data, cursor);
        cursor = expirationDate.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = callOrPut.encode(data, cursor);
        cursor = optionState.encode(data, cursor);
        cursor = priorDayReferencePrice.encode(data, cursor);
        cursor = settlementReferencePrice.encode(data, cursor);
        cursor = settlementReferencePriceType.encode(data, cursor);
        cursor = saoBuyQuantity1.encode(data, cursor);
        cursor = saoSellQuantity1.encode(data, cursor);
        cursor = saoBuyQuantity2.encode(data, cursor);
        cursor = saoSellQuantity2.encode(data, cursor);
        cursor = nonSaoBuyQuantity.encode(data, cursor);
        cursor = nonSaoSellQuantity.encode(data, cursor);
        cursor = totalBuyQuantity.encode(data, cursor);
        cursor = totalSellQuantity.encode(data, cursor);
        cursor = imbalanceSide.encode(data, cursor);
        cursor = imbalanceQuantityUnsigned.encode(data, cursor);
        cursor = mustFillQuantity.encode(data, cursor);
        cursor = matchedQuantity.encode(data, cursor);
        cursor = openingCondition.encode(data, cursor);
        cursor = mbb.encode(data, cursor);
        cursor = mbo.encode(data, cursor);
        if (buffer != null && buffer.length >= 110) {
            System.arraycopy(buffer, 102, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "ProductId" -> Optional.of(productId);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "SecuritySymbol" -> Optional.of(securitySymbol);
            case "ExpirationDate" -> Optional.of(expirationDate);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "CallOrPut" -> Optional.of(callOrPut);
            case "OptionState" -> Optional.of(optionState);
            case "PriorDayReferencePrice" -> Optional.of(priorDayReferencePrice);
            case "SettlementReferencePrice" -> Optional.of(settlementReferencePrice);
            case "SettlementReferencePriceType" -> Optional.of(settlementReferencePriceType);
            case "SaoBuyQuantity1" -> Optional.of(saoBuyQuantity1);
            case "SaoSellQuantity1" -> Optional.of(saoSellQuantity1);
            case "SaoBuyQuantity2" -> Optional.of(saoBuyQuantity2);
            case "SaoSellQuantity2" -> Optional.of(saoSellQuantity2);
            case "NonSaoBuyQuantity" -> Optional.of(nonSaoBuyQuantity);
            case "NonSaoSellQuantity" -> Optional.of(nonSaoSellQuantity);
            case "TotalBuyQuantity" -> Optional.of(totalBuyQuantity);
            case "TotalSellQuantity" -> Optional.of(totalSellQuantity);
            case "ImbalanceSide" -> Optional.of(imbalanceSide);
            case "ImbalanceQuantityUnsigned" -> Optional.of(imbalanceQuantityUnsigned);
            case "MustFillQuantity" -> Optional.of(mustFillQuantity);
            case "MatchedQuantity" -> Optional.of(matchedQuantity);
            case "OpeningCondition" -> Optional.of(openingCondition);
            case "Mbb" -> Optional.of(mbb);
            case "Mbo" -> Optional.of(mbo);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TheoreticalSettlementReferencePriceNotificationMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
        if (!(other instanceof TheoreticalSettlementReferencePriceNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
