package omi.miax.pearloptions.expressorders.meo.v2_2_a.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.AccountField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.AdditionalTextField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.ClearingAccountField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.ClientOrderIdField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.CmtaField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.CoveredUncoveredField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.MpidField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.MvpField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.OpenCloseField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.OrderInstructionField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.OriginField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.PriceField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.ProductIdField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.SideField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.SizeField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.SlapCodesField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.fields.TimeInForceTifField;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.types.Field;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.types.GroupEntry;
import omi.miax.pearloptions.expressorders.meo.v2_2_a.types.PrintOptions;

/**
 * The AutoReplaceOrder record a message holds.
 *
 * <p>Firms can use this format to send a single AutoReplace Order in the Liquidity Unit field of the Bulk Liquidity message</p>
 */
public final class AutoReplaceOrder implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "AutoReplaceOrder";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 55, 1 };

    /**
     * Client order ID
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * Pearl assigned ID of the Member
     */
    private final MpidField mpid = new MpidField();

    /**
     * Pearl Product ID mapped to a given option. It is assigned per trading session and is valid for that session
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Time in force
     */
    private final TimeInForceTifField timeInForceTif = new TimeInForceTifField();

    /**
     * Order instruction
     */
    private final OrderInstructionField orderInstruction = new OrderInstructionField();

    /**
     * Specifies the order origin type
     */
    private final OriginField origin = new OriginField();

    /**
     * Number or price levels up to which the order will trade from the initial market price at time of arrival. Negative value indicates MEO to use Exchange default value
     */
    private final MvpField mvp = new MvpField();

    /**
     * Price that was sent in the Order. 0 for market orders
     */
    private final PriceField price = new PriceField();

    /**
     * Number of contracts
     */
    private final SizeField size = new SizeField();

    /**
     * The side of Product ID to reset
     */
    private final SideField side = new SideField();

    /**
     * Open or close
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Covered or uncovered
     */
    private final CoveredUncoveredField coveredUncovered = new CoveredUncoveredField();

    /**
     * OCC Sub account (Multi-account) for non-MM orders or MM MPID for EEMs sending MM orders (in which case MPID field above becomes Executing MPID)
     */
    private final ClearingAccountField clearingAccount = new ClearingAccountField();

    /**
     * CMTA sent in the order
     */
    private final CmtaField cmta = new CmtaField();

    /**
     * Customer ID defined by the firms
     */
    private final AccountField account = new AccountField();

    /**
     * Additional text that can hold billing, clearing or pertinent information that firms need. This will be passed through for clearing. Replaceable: N
     */
    private final AdditionalTextField additionalText = new AdditionalTextField();

    /**
     * SLAP codes, one bit per code; bit 0 is the least significant bit
     */
    private final SlapCodesField slapCodes = new SlapCodesField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientOrderId, mpid, productId, timeInForceTif, orderInstruction, origin, mvp, price, size, side, openClose, coveredUncovered, clearingAccount, cmta, account, additionalText, slapCodes);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Client order ID
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * Pearl assigned ID of the Member
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Pearl Product ID mapped to a given option. It is assigned per trading session and is valid for that session
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Time in force
     *
     * @return the TimeInForceTif field
     */
    public TimeInForceTifField timeInForceTif() {
        return timeInForceTif;
    }

    /**
     * Order instruction
     *
     * @return the OrderInstruction field
     */
    public OrderInstructionField orderInstruction() {
        return orderInstruction;
    }

    /**
     * Specifies the order origin type
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Number or price levels up to which the order will trade from the initial market price at time of arrival. Negative value indicates MEO to use Exchange default value
     *
     * @return the Mvp field
     */
    public MvpField mvp() {
        return mvp;
    }

    /**
     * Price that was sent in the Order. 0 for market orders
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Number of contracts
     *
     * @return the Size field
     */
    public SizeField size() {
        return size;
    }

    /**
     * The side of Product ID to reset
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Open or close
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * Covered or uncovered
     *
     * @return the CoveredUncovered field
     */
    public CoveredUncoveredField coveredUncovered() {
        return coveredUncovered;
    }

    /**
     * OCC Sub account (Multi-account) for non-MM orders or MM MPID for EEMs sending MM orders (in which case MPID field above becomes Executing MPID)
     *
     * @return the ClearingAccount field
     */
    public ClearingAccountField clearingAccount() {
        return clearingAccount;
    }

    /**
     * CMTA sent in the order
     *
     * @return the Cmta field
     */
    public CmtaField cmta() {
        return cmta;
    }

    /**
     * Customer ID defined by the firms
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Additional text that can hold billing, clearing or pertinent information that firms need. This will be passed through for clearing. Replaceable: N
     *
     * @return the AdditionalText field
     */
    public AdditionalTextField additionalText() {
        return additionalText;
    }

    /**
     * SLAP codes, one bit per code; bit 0 is the least significant bit
     *
     * @return the SlapCodes field
     */
    public SlapCodesField slapCodes() {
        return slapCodes;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!timeInForceTif.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceTifField.BYTE_LENGTH;
        if (!orderInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += OrderInstructionField.BYTE_LENGTH;
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!mvp.parse(data, cursor)) {
            return false;
        }
        cursor += MvpField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!size.parse(data, cursor)) {
            return false;
        }
        cursor += SizeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!coveredUncovered.parse(data, cursor)) {
            return false;
        }
        cursor += CoveredUncoveredField.BYTE_LENGTH;
        if (!clearingAccount.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingAccountField.BYTE_LENGTH;
        if (!cmta.parse(data, cursor)) {
            return false;
        }
        cursor += CmtaField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!additionalText.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalTextField.BYTE_LENGTH;
        if (!slapCodes.parse(data, cursor)) {
            return false;
        }
        cursor += SlapCodesField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientOrderId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = timeInForceTif.encode(data, cursor);
        cursor = orderInstruction.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = mvp.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = size.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = coveredUncovered.encode(data, cursor);
        cursor = clearingAccount.encode(data, cursor);
        cursor = cmta.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = additionalText.encode(data, cursor);
        cursor = slapCodes.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 55, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "Mpid" -> Optional.of(mpid);
            case "ProductId" -> Optional.of(productId);
            case "TimeInForceTif" -> Optional.of(timeInForceTif);
            case "OrderInstruction" -> Optional.of(orderInstruction);
            case "Origin" -> Optional.of(origin);
            case "Mvp" -> Optional.of(mvp);
            case "Price" -> Optional.of(price);
            case "Size" -> Optional.of(size);
            case "Side" -> Optional.of(side);
            case "OpenClose" -> Optional.of(openClose);
            case "CoveredUncovered" -> Optional.of(coveredUncovered);
            case "ClearingAccount" -> Optional.of(clearingAccount);
            case "Cmta" -> Optional.of(cmta);
            case "Account" -> Optional.of(account);
            case "AdditionalText" -> Optional.of(additionalText);
            case "SlapCodes" -> Optional.of(slapCodes);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof AutoReplaceOrder message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof AutoReplaceOrder message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
